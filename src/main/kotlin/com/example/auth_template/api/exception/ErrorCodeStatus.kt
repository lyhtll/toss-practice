package com.example.auth_template.api.exception

import com.example.auth_template.domain.exception.ErrorCode
import org.springframework.http.HttpStatus

val ErrorCode.status: HttpStatus
    get() = when (this) {
        ErrorCode.USER_NOT_FOUND -> HttpStatus.NOT_FOUND
        ErrorCode.USER_ALREADY_EXISTS -> HttpStatus.CONFLICT
        ErrorCode.INVALID_CREDENTIALS -> HttpStatus.UNAUTHORIZED
        ErrorCode.INVALID_TOKEN -> HttpStatus.UNAUTHORIZED
        ErrorCode.VALIDATION_ERROR -> HttpStatus.BAD_REQUEST
        ErrorCode.INTERNAL_ERROR -> HttpStatus.INTERNAL_SERVER_ERROR
    }
