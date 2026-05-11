package com.example.toss_practice.api.controller

import com.example.toss_practice.api.annotation.LoginUser
import com.example.toss_practice.api.request.ConfirmPaymentRequest
import com.example.toss_practice.api.request.CreateOrderRequest
import com.example.toss_practice.api.response.ConfirmPaymentResponse
import com.example.toss_practice.api.response.OrderResponse
import com.example.toss_practice.application.command.ConfirmPaymentCommand
import com.example.toss_practice.application.command.CreateOrderCommand
import com.example.toss_practice.application.usecase.ConfirmPaymentUseCase
import com.example.toss_practice.application.usecase.CreateOrderUseCase
import io.swagger.v3.oas.annotations.Parameter
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/v1/orders")
class OrderController(
    private val createOrderUseCase: CreateOrderUseCase,
    private val confirmPaymentUseCase: ConfirmPaymentUseCase,
) {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createOrder(
        @Parameter(hidden = true)
        @LoginUser userId: UUID,
        @RequestBody request: CreateOrderRequest,
    ): OrderResponse {
        val command = CreateOrderCommand(
            userId = userId,
            items = request.items.map { CreateOrderCommand.Item(it.productId, it.quantity) },
        )
        return OrderResponse(createOrderUseCase.execute(command))
    }

    @PostMapping("/confirm")
    fun confirmPayment(@RequestBody request: ConfirmPaymentRequest): ConfirmPaymentResponse {
        val command = ConfirmPaymentCommand(
            orderId = request.orderId,
            paymentKey = request.paymentKey,
            amount = request.amount,
        )
        return ConfirmPaymentResponse(confirmPaymentUseCase.execute(command))
    }
}