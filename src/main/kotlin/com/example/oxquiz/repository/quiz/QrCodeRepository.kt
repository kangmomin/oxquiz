package com.example.oxquiz.repository.quiz

import com.example.oxquiz.entity.quiz.QrCode
import org.springframework.data.jpa.repository.JpaRepository

interface QrCodeRepository: JpaRepository<QrCode, Int> {

    fun findByCode(code: String): QrCode?
}