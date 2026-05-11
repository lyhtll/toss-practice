package com.example.toss_practice.domain.exception

class UserNotFoundException : AppException(ErrorCode.USER_NOT_FOUND)

class UserAlreadyExistsException : AppException(ErrorCode.USER_ALREADY_EXISTS)

class InvalidCredentialsException : AppException(ErrorCode.INVALID_CREDENTIALS)

