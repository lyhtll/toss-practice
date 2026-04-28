package com.example.auth_template.domain.exception

abstract class AppException(val errorCode: ErrorCode) :
    RuntimeException(errorCode.message)