package com.example.oxquiz.entity.category

import com.example.oxquiz.entity.board.Keyword
import com.example.oxquiz.entity.category.constant.CategoryEnums
import com.example.oxquiz.entity.quiz.Quiz
import jakarta.persistence.*

@Entity
class Category (
    @Id @Column(name = "category_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long?,

    @Column(nullable = false,)
    var category: String?,

    @Enumerated(value = EnumType.STRING)
    @Column(
        nullable = false,
        updatable = false)
    var type: CategoryEnums?,

    @OneToMany(
        fetch = FetchType.LAZY,
        mappedBy = "category",
        cascade = [CascadeType.ALL])
    var keywords: MutableList<Keyword>?,

    @OneToMany(
        fetch = FetchType.LAZY,
        mappedBy = "category",
        cascade = [CascadeType.ALL]
    )
    var quiz: List<Quiz>?,

    @Column(
        nullable = true,
        name = "order_number"
    )
    var order: Long?
) {
    fun updateKeywords(keywords: List<String>) {
        this.keywords = this.keywords!!.mapIndexed {idx, it ->
            it.content = keywords[idx]

            return@mapIndexed it
        }.toMutableList()
    }
}