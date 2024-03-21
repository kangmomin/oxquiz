package com.example.oxquiz.controller.request.board

import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size

class StoreBoardRequest (
    @field: NotNull(message = "인덱스가 존재하지 않습니다.")
    val order: Long,

    @field: NotEmpty(message = "키워드가 없습니다.")
    @field: Size(message = "키워드가 부족하거나 너무 많습니다.", min = 4, max = 4)
    val keywords: List<String>,

    @field: NotEmpty(message = "카테고리 값이 비었습니다.")
    val category: String
)