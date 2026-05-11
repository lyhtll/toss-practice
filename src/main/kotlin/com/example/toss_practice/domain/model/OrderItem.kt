package com.example.toss_practice.domain.model

import java.util.UUID

class OrderItem (
    val id : UUID,
    val orderId : UUID,
    val productId : UUID,
    val quantity : Int,
    val price : Int,
)