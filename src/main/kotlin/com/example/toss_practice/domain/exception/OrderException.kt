package com.example.toss_practice.domain.exception

class StockLockFailedException : AppException(ErrorCode.STOCK_LOCK_FAILED)
class OrderNotConfirmableException : AppException(ErrorCode.ORDER_NOT_CONFIRMABLE)
class OrderNotCancellableException : AppException(ErrorCode.ORDER_NOT_CANCELLABLE)
class OrderNotFoundException : AppException(ErrorCode.ORDER_NOT_FOUND)