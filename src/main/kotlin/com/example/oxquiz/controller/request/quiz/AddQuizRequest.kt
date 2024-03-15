package com.example.oxquiz.controller.request.quiz

import jakarta.validation.constraints.NotNull

data class AddQuizRequest (
    @NotNull
    val content: String,

    @NotNull
    val categoryId: Long,

    @NotNull
    val answer: String,
)