package com.example.toss_practice.api.request

import java.util.UUID

data class ConfirmPaymentRequest(
    val orderId: UUID,
    val paymentKey: String,
    val amount: Int,
)