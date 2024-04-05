package com.example.oxquiz.controller.response

class BoardListResponse (
    val categoryId: Long,
    val categoryName: String,
    val keywords: List<String>,
    val order: Long?
)
