package com.example.oxquiz.controller

import com.example.oxquiz.controller.request.StoreCategoryRequest
import com.example.oxquiz.controller.request.board.UpdateKeywordRequest
import com.example.oxquiz.global.common.BasicResponse
import com.example.oxquiz.service.board.CategoryService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*

@RestController
class BoardGameController(
    private val categoryService: CategoryService
) {

    @GetMapping("/board/{category}")
    fun boardByCategory(@PathVariable category: String) =
        categoryService.rowByCategory(category).let {
            BasicResponse.ok(it)
        }

    @PatchMapping("/keyword/update")
    fun updateKeyword(@RequestBody @Valid updateKeywordRequest: List<UpdateKeywordRequest>) =
        categoryService.updateKeyword(updateKeywordRequest)

}