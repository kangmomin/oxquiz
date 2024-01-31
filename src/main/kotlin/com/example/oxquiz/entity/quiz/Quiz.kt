package com.example.oxquiz.entity.quiz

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
    var content: String,

    @Column(nullable = false,)
    var category: String,

    /**
     * 정답
     */
    @Column(
        nullable = false,
        unique = true)
    var answer: String
)