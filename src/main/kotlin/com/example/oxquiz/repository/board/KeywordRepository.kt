package com.example.oxquiz.repository.board

import com.example.oxquiz.entity.board.Keyword
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface KeywordRepository: JpaRepository<Keyword, Long> {
}