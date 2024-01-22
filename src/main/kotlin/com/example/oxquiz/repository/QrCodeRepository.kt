package com.example.oxquiz.repository

import com.example.oxquiz.entity.QrCode
import org.springframework.data.jpa.repository.JpaRepository

interface QrCodeRepository: JpaRepository<QrCode, Int> {

    fun findByCode(code: String): QrCode?
}