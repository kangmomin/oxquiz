package com.example.oxquiz.exception

import com.example.oxquiz.global.exception.BasicException
import com.example.oxquiz.global.exception.ErrorCode

class CategoryNotFoundException(override val errorCode: ErrorCode = ErrorCode.CATEGORY_NOT_FOUND_ERROR) : BasicException(errorCode) {

}
