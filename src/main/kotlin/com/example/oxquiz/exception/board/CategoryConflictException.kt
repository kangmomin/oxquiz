package com.example.oxquiz.exception.board

import com.example.oxquiz.global.exception.BasicException
import com.example.oxquiz.global.exception.ErrorCode

class CategoryConflictException(override val errorCode: ErrorCode = ErrorCode.CATEGORY_CONFLICT_ERROR) : BasicException(errorCode) {

}
