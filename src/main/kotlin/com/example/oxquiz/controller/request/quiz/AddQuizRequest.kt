package com.example.oxquiz.controller.request.quiz

import com.example.oxquiz.entity.quiz.Quiz
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull

data class AddQuizRequest (
    @NotNull
    val content: String,

    @NotNull
    val categoryId: Long,

    @NotNull
    val answer: String,
)