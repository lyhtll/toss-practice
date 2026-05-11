package com.example.toss_practice.application.usecase

import com.example.toss_practice.application.command.CreateProductCommand
import com.example.toss_practice.application.result.ProductResult
import com.example.toss_practice.domain.model.Product
import com.example.toss_practice.domain.repository.ProductRepository
import com.github.f4b6a3.uuid.UuidCreator
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional
import java.time.Instant

@Component
@Transactional
class CreateProductUseCase(
    private val productRepository: ProductRepository,
) {
    fun execute(command: CreateProductCommand): ProductResult {
        val now = Instant.now()
        val product = productRepository.save(
            Product(
                id = UuidCreator.getTimeOrderedEpoch(),
                name = command.name,
                price = command.price,
                stock = command.stock,
                createdAt = now,
                updatedAt = now,
            )
        )
        return ProductResult(product)
    }
}
