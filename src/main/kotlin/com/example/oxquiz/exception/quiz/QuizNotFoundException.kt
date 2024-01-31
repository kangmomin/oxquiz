package com.example.oxquiz.exception.quiz

import com.example.oxquiz.global.exception.BasicException
import com.example.oxquiz.global.exception.ErrorCode

class QuizNotFoundException(override val errorCode: ErrorCode = ErrorCode.QUIZ_NOT_FOUND_ERROR) : BasicException(errorCode)
