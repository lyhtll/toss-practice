package com.example.toss_practice.domain.exception

abstract class AppException(val errorCode: ErrorCode) :
    RuntimeException(errorCode.message)