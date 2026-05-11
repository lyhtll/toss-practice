package com.example.toss_practice.application.command

import java.util.UUID

data class CreateOrderCommand(
    val userId: UUID,
    val items: List<Item>,
) {
    data class Item(
        val productId: UUID,
        val quantity: Int,
    )
}