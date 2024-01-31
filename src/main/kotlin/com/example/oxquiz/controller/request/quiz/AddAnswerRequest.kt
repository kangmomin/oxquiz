package com.example.oxquiz.controller.request.quiz

import jakarta.validation.constraints.NotEmpty

data class AddAnswerRequest (
    @NotEmpty
    val url: String,
)