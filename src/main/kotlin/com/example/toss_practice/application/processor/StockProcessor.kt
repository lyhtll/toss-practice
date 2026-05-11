package com.example.toss_practice.application.processor

import com.example.toss_practice.application.dto.ConfirmedItem
import com.example.toss_practice.domain.exception.StockLockFailedException
import com.example.toss_practice.domain.model.OrderItem
import com.example.toss_practice.domain.repository.ProductRepository
import com.example.toss_practice.domain.repository.findByIdOrThrow
import org.redisson.api.RedissonClient
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional
import java.util.UUID
import java.util.concurrent.TimeUnit

@Component
class StockProcessor(
    private val productRepository: ProductRepository,
    private val redisson: RedissonClient,
) {
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    fun decrease(productId: UUID, quantity: Int): ConfirmedItem {
        val lock = redisson.getLock("stock-lock:$productId")
        if (!lock.tryLock(0, 5, TimeUnit.SECONDS)) throw StockLockFailedException()
        try {
            val product = productRepository.findByIdOrThrow(productId)
            val decreased = product.decreaseStock(quantity)
            productRepository.save(decreased)
            return ConfirmedItem(decreased, quantity)
        } finally {
            if (lock.isHeldByCurrentThread) lock.unlock()
        }
    }

    fun increase(items: List<OrderItem>) {
        items.forEach { item ->
            val lock = redisson.getLock("stock-lock:${item.productId}")
            if (!lock.tryLock(0, 5, TimeUnit.SECONDS)) throw StockLockFailedException()
            try {
                val product = productRepository.findByIdOrThrow(item.productId)
                productRepository.save(product.increaseStock(item.quantity))
            } finally {
                if (lock.isHeldByCurrentThread) lock.unlock()
            }
        }
    }
}