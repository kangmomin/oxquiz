package com.example.oxquiz.entity

import com.example.oxquiz.entity.constant.GradeEnums
import jakarta.persistence.*

@Entity
data class Answer (

    @Id @Column(name = "answer_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long?,

    @Column(
        nullable = false,
        unique = true,
        updatable = false)
    var url: String?,

    @ManyToOne()
    @JoinColumn(name = "answer")
    var qrcodeId: QrCode?,
)