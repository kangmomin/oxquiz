package com.example.oxquiz.entity

import jakarta.persistence.*

@Entity
data class QrCode (
    @Id @Column(
        name = "QrCodeId",
        nullable = false)
    @GeneratedValue(strategy = GenerationType.TABLE)
    var code: Int?,

    @OneToMany(
        cascade = [CascadeType.ALL],
        mappedBy = "qrcodeId",
        fetch = FetchType.LAZY,)
    var answer: List<Answer>?
)