package com.example.auth_template.domain.exception

enum class ErrorCode (val message: String){
    USER_NOT_FOUND("User not found"),
    USER_ALREADY_EXISTS("User already exists"),
    INVALID_CREDENTIALS("Invalid credentials"),
    INVALID_TOKEN("Invalid token"),
    VALIDATION_ERROR("Invalid input"),
    INTERNAL_ERROR("Internal server error"),
}