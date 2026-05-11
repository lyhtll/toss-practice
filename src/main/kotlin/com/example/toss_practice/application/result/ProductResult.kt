package com.example.toss_practice.application.result

import com.example.toss_practice.domain.model.Product
import java.util.UUID

data class ProductResult(
    val id: UUID,
    val name: String,
    val price: Int,
    val stock: Int,
) {
    constructor(product: Product) : this(
        id = product.id,
        name = product.name,
        price = product.price,
        stock = product.stock,
    )
}