package com.example.oxquiz.repository

import com.example.oxquiz.entity.Quiz
import com.example.oxquiz.entity.constant.GradeEnums
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface QuizRepository: JpaRepository<Quiz, Long> {

    fun findAllByGradeAndLevel(grade: GradeEnums, level: Int): List<Quiz>
    fun existsByAnswerOrContent(answer: String, content: String): Boolean
}