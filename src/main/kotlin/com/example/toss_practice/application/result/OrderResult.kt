package com.example.toss_practice.application.result

import com.example.toss_practice.domain.model.OrderStatus
import java.util.UUID

data class OrderResult(
    val orderId: UUID,
    val totalAmount: Int,
    val status: OrderStatus,
)
