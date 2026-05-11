package com.example.toss_practice.domain.repository

import com.example.toss_practice.domain.exception.ProductNotFoundException
import com.example.toss_practice.domain.model.Product
import java.util.UUID

interface ProductRepository {
    fun findById(id: UUID): Product?
    fun save(product: Product): Product
    fun findAll(): List<Product>
}

fun ProductRepository.findByIdOrThrow(id: UUID): Product =
    findById(id) ?: throw ProductNotFoundException()