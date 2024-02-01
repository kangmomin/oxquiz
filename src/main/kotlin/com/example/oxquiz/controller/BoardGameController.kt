package com.example.oxquiz.controller

import com.example.oxquiz.controller.request.board.AddCategoryRequest
import com.example.oxquiz.controller.request.board.UpdateCategoryRequest
import com.example.oxquiz.controller.request.board.UpdateKeywordRequest
import com.example.oxquiz.global.common.BasicResponse
import com.example.oxquiz.service.board.CategoryService
import org.springframework.web.bind.annotation.*

@RestController
class BoardGameController(
    private val categoryService: CategoryService
) {

    /**
    보드게임의 row 추가
     */
    @PostMapping("/board/add")
    fun addBoardRow(@RequestBody(required = true) addCategoryRequest: AddCategoryRequest) =
        categoryService.addCategory(addCategoryRequest).run {
            BasicResponse.created("카테고리가 생성되었습니다.")
        }

    @GetMapping("/board/{category}")
    fun boardByCategory(@PathVariable category: String) =
        categoryService.rowByCategory(category).let {
            BasicResponse.ok(it)
        }

    @PatchMapping("/category/update")
    fun updateCategory(@RequestBody updateCategoryRequest: UpdateCategoryRequest) =
        categoryService.updateCategory(updateCategoryRequest).run {
            BasicResponse.okMsg("카테고리 이름을 수정하였습니다.")
        }

    @PatchMapping("/keyword/update")
    fun updateKeyword(@RequestBody updateKeywordRequest: List<UpdateKeywordRequest>) =
        categoryService.updateKeyword(updateKeywordRequest)

}