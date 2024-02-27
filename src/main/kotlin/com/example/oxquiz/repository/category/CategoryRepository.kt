package com.example.oxquiz.repository.category

import com.example.oxquiz.entity.category.Category
import com.example.oxquiz.entity.category.constant.CategoryEnums
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CategoryRepository: JpaRepository<Category, Long> {
    fun existsByCategory(category: String): Boolean
    fun findByCategory(category: String): Category?
    fun findByType(type: CategoryEnums): List<Category>
}