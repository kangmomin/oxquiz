package com.example.oxquiz.repository.quiz

import com.example.oxquiz.entity.quiz.Answer
import org.springframework.data.jpa.repository.JpaRepository

interface AnswerRepository: JpaRepository<Answer, Long> {

    fun findByUrl(url: String): Answer?
}