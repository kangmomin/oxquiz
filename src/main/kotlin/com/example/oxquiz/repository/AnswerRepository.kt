package com.example.oxquiz.repository

import com.example.oxquiz.entity.Answer
import org.springframework.data.jpa.repository.JpaRepository

interface AnswerRepository: JpaRepository<Answer, Long> {

    fun findByUrl(url: String): Answer?
}