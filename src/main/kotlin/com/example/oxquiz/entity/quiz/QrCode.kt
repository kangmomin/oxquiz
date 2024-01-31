package com.example.oxquiz.entity.quiz

import jakarta.persistence.*

@Entity
data class QrCode (
    @Id @Column(
        name = "QrCodeId",
        nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var qrcodeId: Long?,

    @Column(
        nullable = false,
        updatable = false,
        scale = 10
    )
    var code: String?,

    @OneToMany(
        cascade = [CascadeType.ALL],
        mappedBy = "qrcodeId",
        fetch = FetchType.LAZY,)
    var answer: List<Answer>?
) {
    constructor(code: String?) : this(null, code, ArrayList())
}