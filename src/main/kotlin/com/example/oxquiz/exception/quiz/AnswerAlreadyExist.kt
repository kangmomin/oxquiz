package com.example.oxquiz.exception.quiz

import com.example.oxquiz.global.exception.BasicException
import com.example.oxquiz.global.exception.ErrorCode

class AnswerAlreadyExist(override val errorCode: ErrorCode = ErrorCode.ANSWER_ALREADY_EXIST_ERROR) : BasicException(errorCode) {

}
