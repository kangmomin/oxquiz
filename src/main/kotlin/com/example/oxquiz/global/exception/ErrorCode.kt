package com.example.oxquiz.global.exception

import org.springframework.http.HttpStatus

enum class ErrorCode(
    val msg: String,
    val status: HttpStatus
) {
    INTERNAL_SERVER_ERROR("서버 에러가 발생하였습니다.", HttpStatus.INTERNAL_SERVER_ERROR),
    WRONG_TYPE_ERROR("인자의 타입이 틀렸습니다.", HttpStatus.BAD_REQUEST),
    WRONG_BODY_ERROR("필수 데이터를 읽을 수 없습니다.", HttpStatus.BAD_REQUEST),
    NOT_FOUND("주소를 찾을 수 없습니다.", HttpStatus.NOT_FOUND),
    QUIZ_ALREADY_EXIST_ERROR("이미 등록된 문제입니다.", HttpStatus.CONFLICT),
    QUIZ_NOT_FOUND_ERROR("문제를 찾을 수 없습니다.", HttpStatus.NO_CONTENT),
    QR_CODE_NOT_FOUND_ERROR("코드를 찾을 수 없습니다.", HttpStatus.NO_CONTENT),
    ANSWER_ALREADY_EXIST_ERROR("이미 등록 완료된 답변의 링크입니다.", HttpStatus.CONFLICT),
    ANSWER_NOT_FOUND_ERROR("답변을 찾을 수 없습니다.", HttpStatus.NO_CONTENT),
    KEYWORD_NOT_ENOUGH_ERROR("키워드가 충분하지 않습니다.", HttpStatus.BAD_REQUEST),
    KEYWORD_TOO_MANY_ERROR("키워드가 너무 많습니다.", HttpStatus.BAD_REQUEST),
    CATEGORY_CONFLICT_ERROR("이미 등록된 카테고리입니다.", HttpStatus.CONFLICT),
    CATEGORY_NOT_FOUND_ERROR("카테고리를 찾을 수 없습니다", HttpStatus.NO_CONTENT),

}