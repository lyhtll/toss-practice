package com.example.toss_practice.api.response

import com.example.toss_practice.application.result.ProductResult
import java.util.UUID

data class ProductResponse(
    val id: UUID,
    val name: String,
    val price: Int,
    val stock: Int,
) {
    constructor(result: ProductResult) : this(
        id = result.id,
        name = result.name,
        price = result.price,
        stock = result.stock,
    )
}
