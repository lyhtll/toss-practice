package com.example.toss_practice.application.usecase

import com.example.toss_practice.application.result.ProductResult
import com.example.toss_practice.domain.repository.ProductRepository
import org.springframework.stereotype.Component

@Component
class GetProductListUseCase(
    private val productRepository: ProductRepository,
) {
    fun execute(): List<ProductResult> =
        productRepository.findAll().map { ProductResult(it) }
}