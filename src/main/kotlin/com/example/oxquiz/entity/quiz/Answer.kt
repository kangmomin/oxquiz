package com.example.oxquiz.entity.quiz

import com.fasterxml.jackson.annotation.JsonIgnore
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name = "qrcodeId")
    var qrcodeId: QrCode?,
)