package com.example.oxquiz.controller.request

import com.example.oxquiz.entity.Quiz
import com.example.oxquiz.entity.constant.GradeEnums
import jakarta.validation.constraints.NotNull

data class AddQuizRequest (
    @NotNull
    val content: String,

    @NotNull
    val grade: GradeEnums,

    val level: Int,

    @NotNull
    val answer: String,
) {
    fun toEntity() =
        Quiz(
            id = null,
            content,
            grade,
            level,
            answer)
}
