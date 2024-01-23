package com.example.oxquiz.controller

import com.example.oxquiz.controller.request.AddAnswerRequest
import com.example.oxquiz.controller.request.AddQuizRequest
import com.example.oxquiz.entity.constant.GradeEnums
import com.example.oxquiz.global.common.BasicResponse
import com.example.oxquiz.service.AnswerService
import com.example.oxquiz.service.QuizService
import jakarta.validation.Valid
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.*

@RestController
class ApiController(
    private val quizService: QuizService,
    private val answerService: AnswerService
) {

    @GetMapping("/quiz/list")
    fun quizList(
        @RequestParam(
            name = "grade",
            defaultValue = "ELEMENTARY") grade: GradeEnums,
        @RequestParam(
            name = "level",
            defaultValue = "1") level: Int
    ) = BasicResponse.ok(quizService.findQuiz(grade, level))

    @GetMapping("/admin/quiz/list")
    fun adminQuizList() =
        BasicResponse.ok(quizService.findAllQuiz())

    @PostMapping("/admin/quiz/add")
    fun quizAdd(@RequestBody @Valid addQuizRequest: AddQuizRequest) =
        quizService.quizAdd(addQuizRequest.toEntity()).run {
            BasicResponse.created(
                BasicResponse.MsgResponse("퀴즈가 생성되었습니다."))
        }

    @DeleteMapping("/admin/quiz/delete/{id}")
    fun quizDelete(@PathVariable("id") quizId: Long) =
        quizService.quizDelete(quizId).run {
            BasicResponse.ok(
                BasicResponse.MsgResponse("문제가 삭제되었습니다."))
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
                  @RequestBody addAnswerRequest: AddAnswerRequest) =
        answerService.addAnswer(code =  qrcode, url = addAnswerRequest.url).run {
            BasicResponse.created("답변이 정상적으로 작성되었습니다.")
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