package com.example.oxquiz.controller

import com.example.oxquiz.controller.request.board.StoreBoardRequest
import com.example.oxquiz.controller.request.board.UpdateKeywordRequest
import com.example.oxquiz.controller.response.BoardListResponse
import com.example.oxquiz.global.common.BasicResponse
import com.example.oxquiz.service.board.CategoryService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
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

    @GetMapping("/board/list")
    fun boardList() =
        BasicResponse.ok(
            categoryService.boardList().map {
                BoardListResponse(
                    categoryId = it.id!!,
                    categoryName = it.category!!,
                    keywords = it.keywords!!.map { k -> k.content!! },
                    order = it.order!!
                )
            }
        )

    @PatchMapping("/board/update")
    fun addBoardGame(
        @RequestBody @Valid storeBoardRequests: List<StoreBoardRequest>
    ) {
        categoryService.updateRow(storeBoardRequests)
        BasicResponse.ok("업데이트를 완료했습니다.")
    }
}