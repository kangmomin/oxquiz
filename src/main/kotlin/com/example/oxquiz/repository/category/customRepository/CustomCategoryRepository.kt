package com.example.oxquiz.repository.category.customRepository

import com.example.oxquiz.entity.category.QCategory
import com.example.oxquiz.entity.category.QCategory.category1
import com.example.oxquiz.entity.category.constant.CategoryEnums
import com.querydsl.jpa.impl.JPAQueryFactory
import org.springframework.stereotype.Component

@Component
class CustomCategoryRepository(
    private val query: JPAQueryFactory
) {

    fun isExistCategory(categoryId: Long?, categoryName: String?, type: CategoryEnums?): Boolean {
        val sql = query.select(category1.count())
            .from(category1)

        if (categoryId != null) sql.where(category1.id.eq(categoryId))
        if (categoryName != null) sql.where(category1.category.eq(categoryName))
        if (type != null) sql.where(category1.type.eq(type))

        return sql.fetchFirst() > 0
    }
}