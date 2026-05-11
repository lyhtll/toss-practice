package com.example.toss_practice.infrastructure.persistence.jpa.entity

import com.example.toss_practice.domain.model.Product
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "products")
class ProductEntity(
    id: UUID,
    createdAt: Instant,
    updatedAt: Instant,
    @Column(nullable = false)
    var name: String,
    @Column(nullable = false)
    var price: Int,
    @Column(nullable = false)
    var stock: Int,
): BaseEntity(
    id = id,
    createdAt = createdAt,
    updatedAt = updatedAt,
)
fun ProductEntity.toDomain(): Product =
    Product(
        id = id,
        name = name,
        price = price,
        stock = stock,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )

fun Product.toEntity(): ProductEntity =
    ProductEntity(
        id = id,
        name = name,
        price = price,
        stock = stock,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )