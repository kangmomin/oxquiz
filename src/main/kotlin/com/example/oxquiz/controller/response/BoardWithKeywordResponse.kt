package com.example.oxquiz.controller.response

import com.example.oxquiz.entity.category.constant.CategoryEnums

class CategoryWithKeywordResponse (
    val categoryId: Long,
    val category: String,
    val type: CategoryEnums,
    val keywords: List<KeywordResponse>,
    val order: Long
) {
    companion object {
        class KeywordResponse (
            val keywordId: Long,
            val content: String
        )
    }
}
