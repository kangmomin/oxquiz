package com.example.oxquiz.service.quiz

import com.example.oxquiz.controller.request.QuizOrderUpdateRequest
import com.example.oxquiz.controller.request.quiz.AddQuizRequest
import com.example.oxquiz.entity.quiz.Quiz
import com.example.oxquiz.exception.CategoryNotFoundException
import com.example.oxquiz.exception.quiz.QuizAlreadyExistException
import com.example.oxquiz.exception.quiz.QuizNotFoundException
import com.example.oxquiz.repository.category.CategoryRepository
import com.example.oxquiz.repository.quiz.QuizRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class QuizService(
    private val quizRepository: QuizRepository,
    private val categoryRepository: CategoryRepository
) {

    fun findQuiz(category: String) =
        categoryRepository.findByCategoryAndTypeOrderByOrderAsc(category).let {
            if (it == null) throw CategoryNotFoundException()
            quizRepository.findAllByCategoryOrderByOrderAsc(it)
        }

    fun findAllQuiz() = quizRepository.findAllByOrderByOrder()

    fun quizAdd(addQuizRequest: AddQuizRequest) =
        addQuizRequest.let {
            val category = categoryRepository.findByIdOrNull(addQuizRequest.categoryId)
                    ?: throw CategoryNotFoundException()
            val quiz = Quiz(
                id = null,
                category = category,
                answer = addQuizRequest.answer,
                content = addQuizRequest.content,
                order = addQuizRequest.order
            )
            if (isQuizExist(it.answer, it.content, it.categoryId)) throw QuizAlreadyExistException()
            quizRepository.save(quiz)
        }

    /**
     * 문제가 이미 있다면 true 아니면 false
     */
    private fun isQuizExist(answer: String, content: String, categoryId: Long) =
        quizRepository.existsByContentAndCategoryId(content, categoryId)

    fun quizDelete(quizId: Long) =
        quizRepository.existsById(quizId).let {
            if (!it) throw QuizNotFoundException()
            quizRepository.deleteById(quizId)
        }

    fun updateOrder(order: List<QuizOrderUpdateRequest>) {
        val ids = order.map {
            it.quizId
        }.toMutableList()

        val quizzes = quizRepository.findAllByIdIn(ids)

        quizzes.forEach {quizEntity ->
            order.forEach {
                if (quizEntity.id == it.quizId) quizEntity.order = it.order
            }
        }
    }
}