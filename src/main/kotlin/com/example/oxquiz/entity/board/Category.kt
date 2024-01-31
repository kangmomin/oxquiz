package com.example.oxquiz.entity.board

import jakarta.persistence.*

@Entity
class Category (
    @Id @Column(name = "category_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long?,

    @Column(nullable = false,)
    var category: String?,

    @OneToMany(
        fetch = FetchType.LAZY,
        mappedBy = "category",
        cascade = [CascadeType.PERSIST, CascadeType.REMOVE])
    var keywords: List<Keyword>?
)