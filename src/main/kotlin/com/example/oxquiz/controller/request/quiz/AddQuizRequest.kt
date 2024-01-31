package com.example.oxquiz.controller.request.quiz

import com.example.oxquiz.entity.quiz.Quiz
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull

data class AddQuizRequest (
    @NotNull
    val content: String,

    @NotEmpty
    val category: String,

    @NotNull
    val answer: String,
) {
    fun toEntity() =
        Quiz(
            id = null,
            content = content,
            answer = answer,
            category = category)
}
