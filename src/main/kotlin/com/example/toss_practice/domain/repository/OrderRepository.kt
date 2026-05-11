package com.example.toss_practice.domain.repository

import com.example.toss_practice.domain.model.Order
import java.util.UUID

interface OrderRepository {
    fun save(order : Order) : Order
    fun findById(id : UUID) : Order?
    fun findExpiredPending() : List<Order>
}
