package com.example.toss_practice.domain.exception

class InsufficientStockException : AppException(ErrorCode.INSUFFICIENT_STOCK)
class ProductNotFoundException : AppException(ErrorCode.PRODUCT_NOT_FOUND)