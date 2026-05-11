package com.example.toss_practice.infrastructure.persistence.jpa.entity

import com.example.toss_practice.domain.model.OrderItem
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "order_items")
class OrderItemEntity(
    id: UUID,
    createdAt: Instant,
    updatedAt: Instant,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    var order: OrderEntity,
    @Column(nullable = false)
    var productId: UUID,
    @Column(nullable = false)
    var quantity: Int,
    @Column(nullable = false)
    var price: Int,
) : BaseEntity(
    id = id,
    createdAt = createdAt,
    updatedAt = updatedAt,
)

fun OrderItemEntity.toDomain(): OrderItem =
    OrderItem(
        id = id,
        orderId = order.id,
        productId = productId,
        quantity = quantity,
        price = price,
    )

fun OrderItem.toEntity(orderEntity: OrderEntity): OrderItemEntity =
    OrderItemEntity(
        id = id,
        order = orderEntity,
        productId = productId,
        quantity = quantity,
        price = price,
        createdAt = orderEntity.createdAt,
        updatedAt = orderEntity.updatedAt,
    )