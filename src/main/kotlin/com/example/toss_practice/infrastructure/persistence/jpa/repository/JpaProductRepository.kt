package com.example.toss_practice.infrastructure.persistence.jpa.repository

import com.example.toss_practice.domain.model.Product
import com.example.toss_practice.domain.repository.ProductRepository
import com.example.toss_practice.infrastructure.persistence.jpa.entity.toDomain
import com.example.toss_practice.infrastructure.persistence.jpa.entity.toEntity
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
class JpaProductRepository(
    private val jpaProductDao: JpaProductDao,
) : ProductRepository {
    override fun findById(id: UUID): Product? = jpaProductDao.findById(id).orElse(null)?.toDomain()

    override fun save(product: Product): Product = jpaProductDao.save(product.toEntity()).toDomain()

    override fun findAll(): List<Product> = jpaProductDao.findAll().map { it.toDomain() }
}