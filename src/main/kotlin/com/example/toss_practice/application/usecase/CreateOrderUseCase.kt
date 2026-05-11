package com.example.toss_practice.application.usecase

import com.example.toss_practice.application.command.CreateOrderCommand
import com.example.toss_practice.application.processor.StockProcessor
import com.example.toss_practice.application.result.OrderResult
import com.example.toss_practice.domain.model.Order
import com.example.toss_practice.domain.model.OrderItem
import com.example.toss_practice.domain.model.OrderStatus
import com.example.toss_practice.domain.repository.OrderRepository
import com.github.f4b6a3.uuid.UuidCreator
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional
import java.time.Instant

@Transactional
@Component
class CreateOrderUseCase(
    private val orderRepository: OrderRepository,
    private val stockProcessor: StockProcessor,
) {
    fun execute(command: CreateOrderCommand): OrderResult {
        val confirmedItems = command.items.map { item ->
            stockProcessor.decrease(item.productId, item.quantity)
        }

        val totalAmount = confirmedItems.sumOf { it.product.price * it.quantity }
        val orderId = UuidCreator.getTimeOrderedEpoch()
        val now = Instant.now()

        val orderItems = confirmedItems.map {
            OrderItem(id = UuidCreator.getTimeOrderedEpoch(), orderId = orderId, productId = it.product.id, price = it.product.price, quantity = it.quantity)
        }

        val order = Order(id = orderId, userId = command.userId, items = orderItems, totalAmount = totalAmount, status = OrderStatus.PENDING, createdAt = now, updatedAt = now, expiredAt = now.plusSeconds(600), version = 0L)
        orderRepository.save(order)

        return OrderResult(orderId = orderId, totalAmount = order.totalAmount, status = order.status)
    }
}