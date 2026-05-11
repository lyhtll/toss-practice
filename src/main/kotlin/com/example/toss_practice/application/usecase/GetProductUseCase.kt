package com.example.toss_practice.application.usecase

import com.example.toss_practice.application.query.GetProductQuery
import com.example.toss_practice.application.result.ProductResult
import com.example.toss_practice.domain.repository.ProductRepository
import com.example.toss_practice.domain.repository.findByIdOrThrow
import org.springframework.stereotype.Component

@Component
class GetProductUseCase(
    private val productRepository: ProductRepository,
) {
    fun execute(query: GetProductQuery): ProductResult {
        val product = productRepository.findByIdOrThrow(query.id)
        return ProductResult(product)
    }
}