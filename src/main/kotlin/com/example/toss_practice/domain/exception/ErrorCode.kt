package com.example.toss_practice.domain.exception

enum class ErrorCode (val message: String){
    USER_NOT_FOUND("User not found"),
    USER_ALREADY_EXISTS("User already exists"),
    INVALID_CREDENTIALS("Invalid credentials"),
    INVALID_TOKEN("Invalid token"),
    VALIDATION_ERROR("Invalid input"),
    INTERNAL_ERROR("Internal server error"),
    INSUFFICIENT_STOCK("Insufficient stock"),
    PRODUCT_NOT_FOUND("Product not found"),
    STOCK_LOCK_FAILED("Failed to lock stock"),
    ORDER_NOT_CONFIRMABLE("Order is not in a confirmable state"),
    ORDER_NOT_CANCELLABLE("Order is not in a cancellable state"),
    ORDER_NOT_FOUND("Order not found"),
}