package com.example.toss_practice.application.command

import java.util.UUID

data class ConfirmPaymentCommand(
    val orderId : UUID,
    val paymentKey : String,
    val amount : Int,
)
