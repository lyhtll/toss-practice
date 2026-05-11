package com.example.toss_practice.application.usecase

import com.example.toss_practice.application.command.ConfirmPaymentCommand
import com.example.toss_practice.application.processor.ConfirmPaymentProcessor
import com.example.toss_practice.application.processor.OrderCancelProcessor
import com.example.toss_practice.application.result.ConfirmPaymentResult
import com.example.toss_practice.infrastructure.toss.TossPaymentClient
import org.springframework.stereotype.Component

@Component
class ConfirmPaymentUseCase(
    private val confirmPaymentProcessor: ConfirmPaymentProcessor,
    private val orderCancelProcessor: OrderCancelProcessor,
    private val tossPaymentClient: TossPaymentClient,
) {

    fun execute(command: ConfirmPaymentCommand): ConfirmPaymentResult {
        val order = confirmPaymentProcessor.validate(command)

        try {
            tossPaymentClient.confirm(command.paymentKey, command.orderId.toString(), command.amount)
            return confirmPaymentProcessor.confirm(order)
        } catch (e: Exception) {
            orderCancelProcessor.cancel(order)
            throw e
        }
    }
}