package com.example.toss_practice.api.request

data class CreateProductRequest(
    val name: String,
    val price: Int,
    val stock: Int,
)
