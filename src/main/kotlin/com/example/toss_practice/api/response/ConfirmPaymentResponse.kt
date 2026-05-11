package com.example.toss_practice.api.response

import com.example.toss_practice.application.result.ConfirmPaymentResult
import com.example.toss_practice.domain.model.OrderStatus
import java.util.UUID

data class ConfirmPaymentResponse(
    val orderId: UUID,
    val status: OrderStatus,
) {
    constructor(result: ConfirmPaymentResult) : this(
        orderId = result.orderId,
        status = result.status,
    )
}