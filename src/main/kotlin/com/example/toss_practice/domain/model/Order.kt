package com.example.toss_practice.domain.model

import com.example.toss_practice.domain.exception.OrderNotCancellableException
import com.example.toss_practice.domain.exception.OrderNotConfirmableException
import java.time.Instant
import java.util.UUID

class Order (
    val id : UUID,
    val userId : UUID,
    val items : List<OrderItem>,
    val totalAmount : Int,
    val status : OrderStatus,
    val createdAt : Instant,
    val updatedAt : Instant,
    val expiredAt : Instant,
    val version : Long,
){
    fun confirm(): Order {
        if (status != OrderStatus.PENDING) throw OrderNotConfirmableException()
        return Order(
            id,
            userId,
            items,
            totalAmount,
            OrderStatus.PAID,
            createdAt,
            Instant.now(),
            expiredAt,
            version)
    }

    fun startCancelling(): Order {
        if (status != OrderStatus.PENDING) throw OrderNotCancellableException()
        return Order(
            id,
            userId,
            items,
            totalAmount,
            OrderStatus.CANCELLING,
            createdAt,
            Instant.now(),
            expiredAt,
            version)
    }

    fun cancel() : Order {
        if (status != OrderStatus.CANCELLING) throw OrderNotCancellableException()
        return Order(
            id,
            userId,
            items,
            totalAmount,
            OrderStatus.CANCELLED,
            createdAt,
            Instant.now(),
            expiredAt,
            version)
    }
}