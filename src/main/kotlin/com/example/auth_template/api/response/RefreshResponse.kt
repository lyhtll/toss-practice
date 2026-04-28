package com.example.auth_template.api.response

data class RefreshResponse(
    val accessToken: String,
    val refreshToken: String,
)
