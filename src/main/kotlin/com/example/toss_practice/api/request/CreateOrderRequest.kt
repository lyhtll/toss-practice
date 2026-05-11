package com.example.toss_practice.api.request

import java.util.UUID

data class CreateOrderRequest(
    val items: List<Item>,
) {
    data class Item(
        val productId: UUID,
        val quantity: Int,
    )
}