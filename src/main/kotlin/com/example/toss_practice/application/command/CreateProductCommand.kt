package com.example.toss_practice.application.command

data class CreateProductCommand(
    val name: String,
    val price: Int,
    val stock: Int,
)