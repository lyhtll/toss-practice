package com.example.toss_practice.application.dto

import com.example.toss_practice.domain.model.Product

data class ConfirmedItem(val product: Product, val quantity: Int)