package com.example.oxquiz.global.exception

import com.example.oxquiz.global.common.BasicResponse
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException
import org.springframework.web.servlet.resource.NoResourceFoundException

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(BasicException::class)
    fun basicException(e: BasicException) = BasicResponse.error(e.errorCode)

    @ExceptionHandler(MethodArgumentTypeMismatchException::class)
    fun wrongTypeExceptionHandler() = BasicResponse.error(ErrorCode.WRONG_TYPE_ERROR)

    @ExceptionHandler(NoResourceFoundException::class)
    fun notFoundExceptionHandler() = BasicResponse.error(ErrorCode.NOT_FOUND)

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun cannotReadBodyExceptionHandler(e: HttpMessageNotReadableException) =
        BasicResponse.error(ErrorCode.WRONG_BODY_ERROR)

    @ExceptionHandler(Exception::class)
    fun exceptionHandler(e: Exception) =
        e.printStackTrace().run {
            BasicResponse.error(ErrorCode.INTERNAL_SERVER_ERROR)
        }
}