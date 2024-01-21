package com.example.oxquiz.controller

import com.example.oxquiz.controller.request.AddQuizRequest
import com.example.oxquiz.entity.constant.GradeEnums
import com.example.oxquiz.global.common.BasicResponse
import com.example.oxquiz.service.QuizService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class ApiController(
    private val quizService: QuizService
) {

    @GetMapping("/quiz")
    fun quizList(
        @RequestParam(
            name = "grade",
            defaultValue = "ELEMENTARY") grade: GradeEnums,
        @RequestParam(
            name = "level",
            defaultValue = "1") level: Int
    ) = BasicResponse.ok(quizService.findQuiz(grade, level))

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
}