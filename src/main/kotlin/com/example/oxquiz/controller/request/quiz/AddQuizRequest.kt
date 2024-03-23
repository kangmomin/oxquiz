package com.example.oxquiz.controller.request.quiz

import com.example.oxquiz.entity.quiz.Quiz
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull

data class AddQuizRequest (
    @field: NotNull
    val content: String,

    @field: NotNull
    val categoryId: Long,

    @field: NotNull
    val answer: String,

    @field: NotNull
    val order: Long
)