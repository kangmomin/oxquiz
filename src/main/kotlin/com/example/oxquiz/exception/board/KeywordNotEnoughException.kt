package com.example.oxquiz.exception.board

import com.example.oxquiz.global.exception.BasicException
import com.example.oxquiz.global.exception.ErrorCode

class KeywordNotEnoughException(
    override val errorCode: ErrorCode = ErrorCode.KEYWORD_NOT_ENOUGH_ERROR
): BasicException(errorCode)