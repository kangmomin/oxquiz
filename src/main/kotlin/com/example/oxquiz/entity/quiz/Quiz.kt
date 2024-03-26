package com.example.oxquiz.entity.quiz

import com.example.oxquiz.entity.category.Category
import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
class Quiz(
    @Id @Column(name = "quiz_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long?,

    /**
     * 질문
     */
    @Column(
        updatable = true,
        unique = true)
    var content: String?,

    @ManyToOne(fetch = FetchType.LAZY,
        cascade = [CascadeType.PERSIST])
    @JsonIgnore
    @JoinColumn(
        updatable = false,
        name = "category_id")
    var category: Category?,

    /**
     * 정답
     */
    @Column(nullable = false)
    var answer: String?,

    /**
     * 정렬하기
     */
    @Column(
        name = "order_number",
        nullable = false
    )
    var order: Long?,
)