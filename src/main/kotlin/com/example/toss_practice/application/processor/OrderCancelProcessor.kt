package com.example.toss_practice.application.processor

import com.example.toss_practice.domain.model.Order
import com.example.toss_practice.domain.repository.OrderRepository
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional

@Component
class OrderCancelProcessor(
    private val orderRepository: OrderRepository,
    private val stockProcessor: StockProcessor,
) {
    @Transactional
    fun cancel(order: Order) {
        val cancelling = orderRepository.save(order.startCancelling())
        stockProcessor.increase(cancelling.items)
        orderRepository.save(cancelling.cancel())
    }
}