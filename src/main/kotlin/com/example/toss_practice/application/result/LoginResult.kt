package com.example.toss_practice.application.result

import java.util.UUID

data class LoginResult(
    val accessToken: String,
    val refreshToken: String,
    val userId: UUID,
    val email: String,
    val username: String,
)