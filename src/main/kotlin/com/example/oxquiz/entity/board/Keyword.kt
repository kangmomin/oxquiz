package com.example.oxquiz.entity.board

import com.example.oxquiz.entity.category.Category
import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
class Keyword (
    @Id
    @Column(name = "keyword_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long?,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    @JsonIgnore
    var category: Category?,

    @Column(nullable = false)
    var content: String?,
)