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

    @ManyToOne(fetch = FetchType.LAZY,)
    @JsonIgnore
    @JoinColumn(
        nullable = false,
        updatable = false,
        name = "category_id")
    var category: Category?,

    /**
     * 정답
     */
    @Column(
        nullable = false,
        unique = true)
    var answer: String?
)