package com.example.oxquiz.repository.board

import com.example.oxquiz.entity.board.Keyword
import org.springframework.data.jpa.repository.JpaRepository

interface KeywordRepository: JpaRepository<Keyword, Long> {
}