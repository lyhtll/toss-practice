package com.example.toss_practice.domain.model

import com.example.toss_practice.domain.exception.InsufficientStockException
import java.time.Instant
import java.util.UUID

class Product (
    val id: UUID,
    val name: String,
    val price: Int,
    val stock: Int,
    val createdAt: Instant,
    val updatedAt: Instant,
){
    fun decreaseStock(quantity: Int): Product {
        if (stock < quantity) throw InsufficientStockException()
        return Product(id, name, price, stock - quantity, createdAt, updatedAt)
    }

    fun increaseStock(quantity: Int): Product {
        return Product(id, name, price, stock + quantity, createdAt, updatedAt)
    }
}