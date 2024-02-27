package com.example.oxquiz.controller.request

import com.example.oxquiz.entity.category.constant.CategoryEnums
import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull

class StoreCategoryRequest (
    @JsonProperty("categoryId")
    val id: Long?,

    @field:JsonProperty("categoryName")
    @field:NotEmpty(message = "카테고리 이름은 필수 값 입니다.")
    val name: String,

    @JsonProperty("categoryType")
    @field:NotNull(message = "type(OXQUIZ || BOARD)은 필수 값 입니다.")
    val type: CategoryEnums
)