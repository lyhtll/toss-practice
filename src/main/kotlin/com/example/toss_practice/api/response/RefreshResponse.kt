package com.example.toss_practice.api.response

data class RefreshResponse(
    val accessToken: String,
    val refreshToken: String,
)
