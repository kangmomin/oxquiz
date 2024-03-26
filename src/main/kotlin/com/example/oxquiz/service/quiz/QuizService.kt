package com.example.oxquiz.service.quiz

import com.example.oxquiz.controller.request.quiz.AddQuizRequest
import com.example.oxquiz.entity.category.Category
import com.example.oxquiz.entity.quiz.Quiz
import com.example.oxquiz.exception.CategoryNotFoundException
import com.example.oxquiz.exception.quiz.QuizAlreadyExistException
import com.example.oxquiz.exception.quiz.QuizNotFoundException
import com.example.oxquiz.repository.category.CategoryRepository
import com.example.oxquiz.repository.category.customRepository.CustomCategoryRepository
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
        categoryRepository.findByCategoryAndType(category).let {
            if (it == null) throw CategoryNotFoundException()
            quizRepository.findAllByCategory(it)
        }

    fun findAllQuiz() = quizRepository.findAll()

    fun quizAdd(addQuizRequest: AddQuizRequest) =
        addQuizRequest.let {
            val category = categoryRepository.findByIdOrNull(addQuizRequest.categoryId)
                    ?: throw CategoryNotFoundException()
            val quiz = Quiz(
                id = null,
                category = category,
                answer = addQuizRequest.answer,
                content = addQuizRequest.content
            )
            if (isQuizExist(it.answer, it.content, category)) throw QuizAlreadyExistException()
            quizRepository.save(quiz)
        }

    /**
     * 문제가 이미 있다면 true 아니면 false
     */
    private fun isQuizExist(answer: String, content: String, category: Category): Boolean {
        return if (answer.uppercase() == "O" || answer.uppercase() == "X") quizRepository.existsByContentAndCategory(content, category)
        else quizRepository.existsByAnswerOrContentAndCategory(answer, content, category)
    }

    fun quizDelete(quizId: Long) =
        quizRepository.existsById(quizId).let {
            if (!it) throw QuizNotFoundException()
            quizRepository.deleteById(quizId)
        }
}