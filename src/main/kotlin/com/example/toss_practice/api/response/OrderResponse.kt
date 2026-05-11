package com.example.toss_practice.api.response

import com.example.toss_practice.application.result.OrderResult
import com.example.toss_practice.domain.model.OrderStatus
import java.util.UUID

data class OrderResponse(
    val orderId: UUID,
    val totalAmount: Int,
    val status: OrderStatus,
) {
    constructor(result: OrderResult) : this(
        orderId = result.orderId,
        totalAmount = result.totalAmount,
        status = result.status,
    )
}