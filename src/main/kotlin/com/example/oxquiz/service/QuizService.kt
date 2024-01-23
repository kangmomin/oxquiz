package com.example.oxquiz.service

import com.example.oxquiz.entity.Quiz
import com.example.oxquiz.entity.constant.GradeEnums
import com.example.oxquiz.exception.QuizAlreadyExistException
import com.example.oxquiz.exception.QuizNotFoundException
import com.example.oxquiz.repository.QuizRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class QuizService(
    private val quizRepository: QuizRepository
) {

    fun findQuiz(grade: GradeEnums, level: Int) =
        quizRepository.findAllByGradeAndLevel(grade, level)

    fun findAllQuiz() = quizRepository.findAll()

    fun quizAdd(quiz: Quiz) =
        quiz.let {
            if (isQuizExist(it.answer, it.content)) throw QuizAlreadyExistException()
            quizRepository.save(it)
        }

    /**
     * 문제가 이미 있다면 true 아니면 false
     */
    private fun isQuizExist(answer: String, content: String) =
        quizRepository.existsByAnswerOrContent(answer, content)

    fun quizDelete(quizId: Long) =
        quizRepository.existsById(quizId).let {
            if (!it) throw QuizNotFoundException()
            quizRepository.deleteById(quizId)
        }
}