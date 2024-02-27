package com.example.oxquiz.controller

import com.example.oxquiz.controller.request.StoreCategoryRequest
import com.example.oxquiz.controller.response.CategoryListResponse
import com.example.oxquiz.entity.category.constant.CategoryEnums
import com.example.oxquiz.global.common.BasicResponse
import com.example.oxquiz.service.board.CategoryService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/category")
class CategoryController(
    private val categoryService: CategoryService
) {

    @PostMapping("/store")
    fun storeCategory(
        @RequestBody @Valid storeCategoryRequest: List<StoreCategoryRequest>) =
        categoryService.storeCategory(storeCategoryRequest).run {
            BasicResponse.created("카테고리를 저장하였습니다.")
        }

    @GetMapping("/list/{type}")
    fun categoryList(
        @PathVariable(name = "type", required = true) type: CategoryEnums
    ) = categoryService.categoryList(type).let {
        val categoryResponse = it.map { category ->
            CategoryListResponse(
                categoryId = category.id!!,
                categoryName = category.category!!,
            )
        }

        BasicResponse.ok(categoryResponse)
    }
}