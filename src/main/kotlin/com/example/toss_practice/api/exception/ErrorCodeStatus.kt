package com.example.toss_practice.api.exception

import com.example.toss_practice.domain.exception.ErrorCode
import org.springframework.http.HttpStatus

val ErrorCode.status: HttpStatus
    get() = when (this) {
        ErrorCode.USER_NOT_FOUND -> HttpStatus.NOT_FOUND
        ErrorCode.USER_ALREADY_EXISTS -> HttpStatus.CONFLICT
        ErrorCode.INVALID_CREDENTIALS -> HttpStatus.UNAUTHORIZED
        ErrorCode.INVALID_TOKEN -> HttpStatus.UNAUTHORIZED
        ErrorCode.VALIDATION_ERROR -> HttpStatus.BAD_REQUEST
        ErrorCode.INTERNAL_ERROR -> HttpStatus.INTERNAL_SERVER_ERROR
        ErrorCode.INSUFFICIENT_STOCK -> HttpStatus.CONFLICT
        ErrorCode.PRODUCT_NOT_FOUND -> HttpStatus.NOT_FOUND
        ErrorCode.STOCK_LOCK_FAILED -> HttpStatus.CONFLICT
        ErrorCode.ORDER_NOT_CANCELLABLE -> HttpStatus.CONFLICT
        ErrorCode.ORDER_NOT_CONFIRMABLE -> HttpStatus.CONFLICT
        ErrorCode.ORDER_NOT_FOUND -> HttpStatus.NOT_FOUND
    }
