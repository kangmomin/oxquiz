package com.example.oxquiz.exception.quiz

import com.example.oxquiz.global.exception.BasicException
import com.example.oxquiz.global.exception.ErrorCode

class AnswerNotFoundException(override val errorCode: ErrorCode = ErrorCode.ANSWER_NOT_FOUND_ERROR) : BasicException(errorCode) {

}
