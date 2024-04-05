package com.example.oxquiz.service.board

import com.example.oxquiz.controller.request.StoreCategoryRequest
import com.example.oxquiz.controller.request.board.CreateBoard
import com.example.oxquiz.controller.request.board.StoreBoardRequest
import com.example.oxquiz.entity.board.Keyword
import com.example.oxquiz.entity.category.Category
import com.example.oxquiz.entity.category.constant.CategoryEnums
import com.example.oxquiz.exception.CategoryNotFoundException
import com.example.oxquiz.exception.board.CategoryConflictException
import com.example.oxquiz.repository.board.KeywordRepository
import com.example.oxquiz.repository.category.CategoryRepository
import com.example.oxquiz.repository.category.customRepository.CustomCategoryRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class CategoryService(
    private val categoryRepository: CategoryRepository,
    private val customCategoryRepository: CustomCategoryRepository,
    private val keywordRepository: KeywordRepository
) {

    fun storeCategory(storeCategoryRequests: List<StoreCategoryRequest>) {
        storeCategoryRequests.forEach {storeCategoryRequest ->
            if (storeCategoryRequest.id == null) {
                val isExistCategory = customCategoryRepository.isExistCategory(
                    categoryId = null,
                    categoryName = storeCategoryRequest.name,
                    type = storeCategoryRequest.type)
                if (isExistCategory) throw CategoryConflictException()
            } else {
                val isExistCategory = customCategoryRepository.isExistCategory(
                    storeCategoryRequest.id, null, null)

                if (!isExistCategory) throw CategoryNotFoundException()
            }

            if (storeCategoryRequest.id == null) createCategory(storeCategoryRequest)
            else updateCategory(storeCategoryRequest)
        }
    }

    fun createBoardCategories(dtos: List<CreateBoard>) {
        val categories = categoryRepository.findByType(CategoryEnums.BOARD)
        categories.forEach {
            categoryRepository.delete(it)
        }
        dtos.forEach {
            createBoardCategory(it)
        }
    }

    fun createBoardCategory(dto: CreateBoard) {
        val category = Category(
            type = CategoryEnums.BOARD,
            category = dto.category,
            id = null,
            quiz = null,
            keywords = null,
            order = null
        )

        var keywords: MutableList<Keyword>? = dto.keywords.map {
            Keyword(
                id = null,
                category = category,
                content = it
            )
        }.toMutableList()

        category.keywords = keywords

        categoryRepository.save(category)
    }

    private fun updateCategory(storeCategoryRequest: StoreCategoryRequest) =
        categoryRepository.findByIdOrNull(storeCategoryRequest.id).let {
            if (it == null) throw CategoryNotFoundException()
            it.category = storeCategoryRequest.name
        }

    fun createCategory(storeCategoryRequest: StoreCategoryRequest) {
        var keywords: MutableList<Keyword>? = null

        val category = Category(
            type = storeCategoryRequest.type,
            category = storeCategoryRequest.name,
            id = null,
            quiz = null,
            keywords = null,
            order = null
        )
        if (storeCategoryRequest.type == CategoryEnums.BOARD) {
            keywords = ArrayList()
            for (i: Int in 0..3)
                keywords.add(
                    Keyword(
                        id = null,
                        category = category,
                        content = ""),
                )
        }

        category.keywords = keywords

        categoryRepository.save(category)
    }

    fun rowByCategory(categoryName: String) =
        categoryRepository.findAllByCategoryAndType(categoryName).let {
            if (it == null) throw CategoryNotFoundException()
            // fetch가 lazy라 keyword 들 호출용
            it.keywords!!.map { keyword ->
                keyword.content
            }

            it
        }


    fun updateRow(storeBoardRequests: List<StoreBoardRequest>) {
        val categories = storeBoardRequests.map {
            it.category
        }

        val categoryEntities = categoryRepository.findAllByCategoryInAndType(categories)
        if (categoryEntities.isEmpty()) throw CategoryNotFoundException()

        categoryEntities.forEach { category ->
             storeBoardRequests.forEach { sbr ->
                if (category.category == sbr.category) {
                    category.updateKeywords(sbr.keywords)
                    category.order = sbr.order
                }
            }
        }
    }

    fun categoryList(type: CategoryEnums) = categoryRepository.findByType(type)
    fun boardList() =
        categoryRepository.findByType().map {
            it.keywords!!.forEach {
                it.category
            }
            it
        }
}