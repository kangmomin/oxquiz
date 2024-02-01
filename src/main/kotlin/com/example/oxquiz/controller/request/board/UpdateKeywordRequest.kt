package com.example.oxquiz.controller.request.board

import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull

data class UpdateKeywordRequest (
    @NotNull
    val keywordId: Long,

    @NotEmpty
    val content: String,
)
