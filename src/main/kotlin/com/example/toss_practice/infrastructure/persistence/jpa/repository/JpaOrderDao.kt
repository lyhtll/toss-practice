package com.example.toss_practice.infrastructure.persistence.jpa.repository

import com.example.toss_practice.infrastructure.persistence.jpa.entity.OrderEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import java.time.Instant
import java.util.UUID

interface JpaOrderDao : JpaRepository<OrderEntity, UUID> {
    @Query("SELECT DISTINCT o FROM OrderEntity o JOIN FETCH o.items WHERE o.status = :status AND o.expiredAt < :now")
    fun findByStatusAndExpiredAtBefore(status: String, now: Instant): List<OrderEntity>
}