package com.example.oxquiz.controller

import com.example.oxquiz.controller.request.QuizOrderUpdateRequest
import com.example.oxquiz.controller.request.quiz.AddAnswerRequest
import com.example.oxquiz.controller.request.quiz.AddQuizRequest
import com.example.oxquiz.controller.response.QuizListResponse
import com.example.oxquiz.global.common.BasicResponse
import com.example.oxquiz.service.quiz.AnswerService
import com.example.oxquiz.service.quiz.QuizService
import jakarta.validation.Valid
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
class QuizGameController(
    private val quizService: QuizService,
    private val answerService: AnswerService
) {

    @GetMapping("/quiz/list")
    fun quizList(
        @RequestParam(
            name = "category") category: String
    ) = BasicResponse.ok(quizService.findQuiz(category))

    @GetMapping("/admin/quiz/list")
    fun adminQuizList() =
        BasicResponse.ok(quizService.findAllQuiz().map {
            QuizListResponse(
                quizId = it.id!!,
                answer = it.answer!!,
                content = it.content!!,
                category = it.category!!.category!!
                )
        })

    @PostMapping("/admin/quiz/add")
    fun quizAdd(@RequestBody @Valid addQuizRequest: AddQuizRequest) =
        quizService.quizAdd(addQuizRequest).run {
            BasicResponse.created(
                BasicResponse.MsgResponse("퀴즈가 생성되었습니다."))
        }

    @DeleteMapping("/admin/quiz/delete/{id}")
    fun quizDelete(@PathVariable("id") quizId: Long) =
        quizService.quizDelete(quizId).run {
            BasicResponse.ok(
                BasicResponse.MsgResponse("문제가 삭제되었습니다."))
        }

    @PatchMapping("/admin/quiz/order")
    fun quizOrderUpdate(
        @RequestBody order: List<QuizOrderUpdateRequest>
    ): ResponseEntity<BasicResponse.MsgResponse> {
        quizService.updateOrder(order)
        return BasicResponse.ok("순번을 업데이트 하였습니다.")
    }

    @GetMapping("/qrcode")
    fun qrcodeGenerate() =
        BasicResponse.ok(
            answerService.generateQrCode(),
            HttpHeaders().apply {
                contentType = MediaType.IMAGE_PNG
            })

    @PostMapping("/answer/add/{qrcode}")
    fun addAnswer(@PathVariable("qrcode") qrcode: String,
                  @RequestBody addAnswerRequest: AddAnswerRequest
    ): ResponseEntity<BasicResponse.MsgResponse> =
        answerService.addAnswer(code =  qrcode, url = addAnswerRequest.url).run {
            return BasicResponse.created("답변이 정상적으로 작성되었습니다.")
        }

    @GetMapping("/answer/list/{code}")
    fun answerList(@PathVariable("code") code: String) =
        BasicResponse.ok(answerService.answerList(code))

    @DeleteMapping("/admin/answer/delete/{answerId}")
    fun deleteAnswer(@PathVariable("answerId") answerId: Long) =
        BasicResponse.ok(
            answerService.deleteAnswer(answerId).run {
                BasicResponse.MsgResponse("답변을 삭제하였습니다.")})
}