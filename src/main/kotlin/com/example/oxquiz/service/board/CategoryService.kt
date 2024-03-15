package com.example.oxquiz.service.board

import com.example.oxquiz.controller.request.StoreCategoryRequest
import com.example.oxquiz.controller.request.board.UpdateKeywordRequest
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

    private fun updateCategory(storeCategoryRequest: StoreCategoryRequest) =
        categoryRepository.findByIdOrNull(storeCategoryRequest.id).let {
            if (it == null) throw CategoryNotFoundException()
            it.category = storeCategoryRequest.name
        }

    private fun createCategory(storeCategoryRequest: StoreCategoryRequest) =
        categoryRepository.save(
            Category(
                type = storeCategoryRequest.type,
                category = storeCategoryRequest.name,
                id = null,
                quiz = null,
                keywords = null,))

    fun rowByCategory(categoryName: String) =
        categoryRepository.findByCategory(categoryName).let {
            if (it == null) throw CategoryNotFoundException()
            // fetch가 lazy라 keyword 들 호출용
            it.keywords!!.map { keyword ->
                keyword.content
            }

            it
        }


    fun updateKeyword(updateKeywordRequest: List<UpdateKeywordRequest>) =
        updateKeywordRequest.let {
            val ids = it.map { updateKeyword ->
                updateKeyword.keywordId
            }

            val keywords = keywordRepository.findAllById(ids)

            keywords.forEachIndexed { idx, keyword ->
                updateKeywordRequest.map { singleUpdateKeywordRequest ->
                    if (keyword.id == singleUpdateKeywordRequest.keywordId)
                        keyword.content = updateKeywordRequest[idx].content
                }
            }
        }

    fun categoryList(type: CategoryEnums) = categoryRepository.findByType(type)
}