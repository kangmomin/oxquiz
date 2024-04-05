package com.example.oxquiz.repository.quiz

import com.example.oxquiz.entity.category.Category
import com.example.oxquiz.entity.quiz.Quiz
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface QuizRepository: JpaRepository<Quiz, Long> {

    fun findAllByCategoryOrderByOrderAsc(category: Category): List<Quiz>
    fun findAllByOrderByOrder(): List<Quiz>
    fun existsByAnswerOrContentAndCategoryId(answer: String, content: String, categoryId: Long): Boolean

    fun existsByContentAndCategoryId(content: String, categoryId: Long): Boolean

    fun findAllByIdIn(id: MutableCollection<Long>): List<Quiz>
}