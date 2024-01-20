package com.example.oxquiz.entity

import com.example.oxquiz.entity.constant.GradeEnums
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

    @Enumerated(EnumType.STRING)
    @Column(
        nullable = false,
        updatable = true)
    var grade: GradeEnums,

    @Column(nullable = false)
    var level: Int,

    /**
     * 정답
     */
    @Column(
        nullable = false,
        unique = true)
    var answer: String
)