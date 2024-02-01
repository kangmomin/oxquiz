package com.example.oxquiz.service.board

import com.example.oxquiz.controller.request.board.AddCategoryRequest
import com.example.oxquiz.controller.request.board.UpdateCategoryRequest
import com.example.oxquiz.controller.request.board.UpdateKeywordRequest
import com.example.oxquiz.entity.board.Category
import com.example.oxquiz.entity.board.Keyword
import com.example.oxquiz.exception.CategoryNotFoundException
import com.example.oxquiz.exception.board.CategoryConflictException
import com.example.oxquiz.exception.board.KeywordNotEnoughException
import com.example.oxquiz.exception.board.KeywordTooManyException
import com.example.oxquiz.repository.board.CategoryRepository
import com.example.oxquiz.repository.board.KeywordRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class CategoryService(
    private val categoryRepository: CategoryRepository,
    private val keywordRepository: KeywordRepository
) {

    fun addCategory(addCategoryRequest: AddCategoryRequest): Category {
        val category = Category(
            category = addCategoryRequest.name,
            id = null,
            keywords = null)

        return addCategoryRequest.let {
            if (it.keywords.size < 4) throw KeywordNotEnoughException()
            if (it.keywords.size > 4) throw KeywordTooManyException()
            if (categoryRepository.existsByCategory(it.name)) throw CategoryConflictException()

            val keywords: MutableList<Keyword> = ArrayList()

            addCategoryRequest.keywords.map { keyword ->
                keywords += Keyword(
                    id = null,
                    category = category,
                    content = keyword
                )
            }

            category.keywords = keywords

            categoryRepository.save(category)
        }
    }

    fun rowByCategory(categoryName: String) =
        categoryRepository.findByCategory(categoryName).let {
            if (it == null) throw CategoryNotFoundException()
            // fetch가 lazy라 keyword 들 호출용
            it.keywords!!.map { keyword ->
                keyword.content
            }

            it
        }

    fun updateCategory(updateCategoryRequest: UpdateCategoryRequest) =
        categoryRepository.findByIdOrNull(updateCategoryRequest.id).let {
            if (it == null) throw CategoryNotFoundException()
            it.category = updateCategoryRequest.name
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
}