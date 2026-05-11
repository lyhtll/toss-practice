package com.example.toss_practice.infrastructure.persistence.jpa.entity

import com.example.toss_practice.domain.model.Order
import com.example.toss_practice.domain.model.OrderStatus
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import jakarta.persistence.Version
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "orders")
class OrderEntity(
    id : UUID,
    createdAt : Instant,
    updatedAt : Instant,
    @Column(nullable = false)
    var userId: UUID,
    @Column(nullable = false)
    var totalAmount : Int,
    @OneToMany(mappedBy = "order", cascade = [(CascadeType.ALL)])
    var items : MutableList<OrderItemEntity>,
    @Column(nullable = false)
    var status : String,
    @Column(nullable = false)
    var expiredAt : Instant,
    @Version
    var version : Long = 0L,
) : BaseEntity(
    id = id,
    createdAt = createdAt,
    updatedAt = updatedAt,
)

fun OrderEntity.toDomain(): Order =
    Order(
        id = id,
        userId = userId,
        totalAmount = totalAmount,
        status = OrderStatus.valueOf(status),
        items = items.map { it.toDomain() },
        createdAt = createdAt,
        updatedAt = updatedAt,
        expiredAt = expiredAt,
        version = version,
    )

fun Order.toEntity(): OrderEntity {
    val orderEntity = OrderEntity(
        id = id,
        userId = userId,
        totalAmount = totalAmount,
        status = status.name,
        items = mutableListOf(),
        createdAt = createdAt,
        updatedAt = updatedAt,
        expiredAt = expiredAt,
        version = version,
    )
    orderEntity.items.addAll(items.map { it.toEntity(orderEntity) })
    return orderEntity
}
