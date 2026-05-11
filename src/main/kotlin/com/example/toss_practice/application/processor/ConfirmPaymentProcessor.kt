package com.example.toss_practice.application.processor

import com.example.toss_practice.application.command.ConfirmPaymentCommand
import com.example.toss_practice.application.result.ConfirmPaymentResult
import com.example.toss_practice.domain.exception.OrderNotConfirmableException
import com.example.toss_practice.domain.exception.OrderNotFoundException
import com.example.toss_practice.domain.model.Order
import com.example.toss_practice.domain.model.OrderStatus
import com.example.toss_practice.domain.repository.OrderRepository
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional

@Component
class ConfirmPaymentProcessor(
    private val orderRepository: OrderRepository,
) {
    @Transactional(readOnly = true)
    fun validate(command: ConfirmPaymentCommand): Order {
        val order = orderRepository.findById(command.orderId)
            ?: throw OrderNotFoundException()
        if (order.status != OrderStatus.PENDING) throw OrderNotConfirmableException()
        if (order.totalAmount != command.amount) throw OrderNotConfirmableException()
        return order
    }

    @Transactional
    fun confirm(order: Order): ConfirmPaymentResult {
        val confirmed = orderRepository.save(order.confirm())
        return ConfirmPaymentResult(orderId = confirmed.id, status = confirmed.status)
    }
}