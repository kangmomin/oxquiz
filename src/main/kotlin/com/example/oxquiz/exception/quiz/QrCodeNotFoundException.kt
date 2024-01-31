package com.example.oxquiz.exception.quiz

import com.example.oxquiz.global.exception.BasicException
import com.example.oxquiz.global.exception.ErrorCode

class QrCodeNotFoundException(override val errorCode: ErrorCode = ErrorCode.QR_CODE_NOT_FOUND_ERROR) : BasicException(errorCode)
