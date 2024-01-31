package com.example.oxquiz.controller.request.board

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull

data class UpdateCategoryRequest (
    @JsonProperty("categoryId")
    @NotNull
    val id: Long,

    @JsonProperty("categoryName")
    @NotEmpty
    val name: String,
)
