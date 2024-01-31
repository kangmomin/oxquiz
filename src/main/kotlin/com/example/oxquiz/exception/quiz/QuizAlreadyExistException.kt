package com.example.oxquiz.exception.quiz

import com.example.oxquiz.global.exception.BasicException
import com.example.oxquiz.global.exception.ErrorCode

class QuizAlreadyExistException(override val errorCode: ErrorCode = ErrorCode.QUIZ_ALREADY_EXIST_ERROR) : BasicException(errorCode)
