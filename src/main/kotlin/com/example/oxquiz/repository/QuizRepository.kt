package com.example.oxquiz.repository

import com.example.oxquiz.entity.Quiz
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface QuizRepository: JpaRepository<Quiz, Long> {

    fun findAllByCategory(category: String): List<Quiz>
    fun existsByAnswerOrContent(answer: String, content: String): Boolean
}