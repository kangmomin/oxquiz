package com.example.oxquiz.exception.board

import com.example.oxquiz.global.exception.BasicException
import com.example.oxquiz.global.exception.ErrorCode

class KeywordTooManyException(
    override val errorCode: ErrorCode = ErrorCode.KEYWORD_TOO_MANY_ERROR
): BasicException(errorCode)