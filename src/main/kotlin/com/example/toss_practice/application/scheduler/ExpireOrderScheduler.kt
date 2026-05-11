package com.example.toss_practice.application.scheduler

import com.example.toss_practice.application.processor.OrderCancelProcessor
import com.example.toss_practice.domain.repository.OrderRepository
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component
import java.time.Instant

@Component
class ExpireOrderScheduler(
    private val orderRepository: OrderRepository,
    private val orderCancelProcessor: OrderCancelProcessor,
) {
    @Scheduled(fixedDelay = 60000)
    fun expireOrders() {
        val now = Instant.now()
        orderRepository.findExpiredPending().forEach { order ->
            try {
                orderCancelProcessor.cancel(order)
            } catch (e: Exception) {
            }
        }
    }
}