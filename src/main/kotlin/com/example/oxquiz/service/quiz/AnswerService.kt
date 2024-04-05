package com.example.oxquiz.service.quiz

import com.example.oxquiz.controller.response.QRResponse
import com.example.oxquiz.entity.quiz.Answer
import com.example.oxquiz.entity.quiz.QrCode
import com.example.oxquiz.exception.quiz.AnswerAlreadyExist
import com.example.oxquiz.exception.quiz.AnswerNotFoundException
import com.example.oxquiz.exception.quiz.QrCodeNotFoundException
import com.example.oxquiz.repository.quiz.AnswerRepository
import com.example.oxquiz.repository.quiz.QrCodeRepository
import com.google.zxing.BarcodeFormat
import com.google.zxing.client.j2se.MatrixToImageWriter
import com.google.zxing.qrcode.QRCodeWriter
import org.springframework.beans.factory.annotation.Value
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import java.io.ByteArrayOutputStream

@Service
class AnswerService(
    @Value("\${basic-url}")
    private val basicUrl: String,
    private val qrCodeRepository: QrCodeRepository,
    private val answerRepository: AnswerRepository,
) {

    fun addAnswer(url: String, code: String) =
        qrCodeRepository.findByCode(code).let {
            if (it == null) throw QrCodeNotFoundException()

            val urlList = answerRepository.findAll().map { answer -> answer.url }
            if (url in urlList) throw AnswerAlreadyExist()

            answerRepository.save(
                Answer(
                    id = null,
                    url = url,
                    qrcodeId = it)
            )
        }

    fun answerList(code: String) =
        qrCodeRepository.findByCode(code).let {
            if (it == null) throw QrCodeNotFoundException()

            // list 형식으로 답변 리스트 출력
            it.answer ?: ArrayList()
        }


    fun generateQrCode(): QRResponse {
        var uniqueKey: String
        val codes = qrCodeRepository.findAll().map {
            it.code
        }

        do {
            uniqueKey = generateUniqueCode()
        } while(uniqueKey in codes)

        val qrCode = QRCodeWriter()
        val url = "${basicUrl}pages/canvas.html?qrcode=${uniqueKey}"
        val encodedQrCode = qrCode.encode(url, BarcodeFormat.QR_CODE, 400, 400)

        qrCodeRepository.save(QrCode(uniqueKey))
        val byteArray = ByteArrayOutputStream().use { outputStream ->
            MatrixToImageWriter.writeToStream(encodedQrCode, "PNG", outputStream)
            outputStream.toByteArray()
        }

        return QRResponse(
            qrcode = byteArray,
            uniqueKey = uniqueKey
        )
    }

    fun deleteAnswer(id: Long) =
        answerRepository.findByIdOrNull(id).let {
            if (it == null) throw AnswerNotFoundException()

            answerRepository.delete(it)
        }


    fun generateUniqueCode() =
        (1..10)
            .map { "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".random() }
            .joinToString("")
}