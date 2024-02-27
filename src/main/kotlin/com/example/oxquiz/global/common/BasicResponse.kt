package com.example.oxquiz.global.common

import com.example.oxquiz.global.exception.ErrorCode
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

data class BasicResponse<T> (
    val data: T,
    val status: Int,
) {

    companion object {
        fun error(errorInfo: ErrorCode) = ResponseEntity
            .status(errorInfo.status)
            .body(MsgResponse(errorInfo.msg))

        fun ok(data: Any, headers: HttpHeaders?) = ResponseEntity
            .status(200)
            .headers(headers)
            .body(data)

        fun ok(data: Any) = ResponseEntity
            .status(200)
            .body(data)

        fun ok(data: String) = ResponseEntity
            .status(200)
            .body(MsgResponse(data))

        fun customStatus(data: Any, httpStatus: HttpStatus) = ResponseEntity
            .status(httpStatus)
            .body(data)

        fun customStatus(data: String, httpStatus: HttpStatus) = ResponseEntity
            .status(httpStatus)
            .body(MsgResponse(data))

        fun created(data: Any?) = ResponseEntity
            .status(201)
            .body(data)

        fun created(data: String) = ResponseEntity
            .status(201)
            .body(MsgResponse(data))
    }

    data class MsgResponse (
        val message: String
    )
}