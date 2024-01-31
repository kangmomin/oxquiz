package com.example.oxquiz.repository.board

import com.example.oxquiz.entity.board.Category
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CategoryRepository: JpaRepository<Category, Long> {
    fun existsByCategory(category: String): Boolean
    fun findByCategory(category: String): Category?
}