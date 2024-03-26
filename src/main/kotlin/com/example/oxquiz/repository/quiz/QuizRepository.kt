package com.example.oxquiz.repository.quiz

import com.example.oxquiz.entity.category.Category
import com.example.oxquiz.entity.quiz.Quiz
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface QuizRepository: JpaRepository<Quiz, Long> {

    fun findAllByCategory(category: Category): List<Quiz>
    fun existsByAnswerOrContentAndCategory(answer: String, content: String, category: Category): Boolean
    fun existsByContentAndCategory(content: String, category: Category): Boolean
}