package com.example.auth_template.api.response

data class RegisterResponse(
    val accessToken: String,
    val refreshToken: String,
)
