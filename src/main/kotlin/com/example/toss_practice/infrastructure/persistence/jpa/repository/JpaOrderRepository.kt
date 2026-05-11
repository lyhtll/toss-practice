package com.example.toss_practice.infrastructure.persistence.jpa.repository

import com.example.toss_practice.domain.model.Order
import com.example.toss_practice.domain.repository.OrderRepository
import com.example.toss_practice.infrastructure.persistence.jpa.entity.toDomain
import com.example.toss_practice.infrastructure.persistence.jpa.entity.toEntity
import org.springframework.stereotype.Repository
import java.time.Instant
import java.util.UUID

@Repository
class JpaOrderRepository(
    private val jpaOrderDao: JpaOrderDao
) : OrderRepository {
    override fun save(order: Order): Order = jpaOrderDao.save(order.toEntity()).toDomain()

    override fun findById(id: UUID): Order? = jpaOrderDao.findById(id).orElse(null)?.toDomain()
    override fun findExpiredPending(): List<Order> = jpaOrderDao.findByStatusAndExpiredAtBefore("PENDING", Instant.now()).map { it.toDomain() }
}