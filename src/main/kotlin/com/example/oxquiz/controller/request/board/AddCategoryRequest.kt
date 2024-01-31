package com.example.oxquiz.controller.request.board

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotEmpty

data class AddCategoryRequest (
    @JsonProperty("category_name")
    @NotEmpty
    val name: String,

    @NotEmpty
    val keywords: List<String>
)
