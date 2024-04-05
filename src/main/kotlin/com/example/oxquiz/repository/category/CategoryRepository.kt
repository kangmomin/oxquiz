package com.example.oxquiz.repository.category

import com.example.oxquiz.entity.category.Category
import com.example.oxquiz.entity.category.constant.CategoryEnums
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CategoryRepository: JpaRepository<Category, Long> {
    fun existsByCategory(category: String): Boolean
    /** quiz 를 위한 겁색 */
    fun findByCategoryAndTypeOrderByOrderAsc(category: String, type: CategoryEnums = CategoryEnums.OXQUIZ): Category?

    /** board 를 위한 겁색 */
    fun findAllByCategoryInAndType(category: List<String>, type: CategoryEnums = CategoryEnums.BOARD): List<Category>
    fun findAllByCategoryAndType(category: String, type: CategoryEnums = CategoryEnums.BOARD): Category?
    fun findByType(type: CategoryEnums = CategoryEnums.BOARD): List<Category>
}