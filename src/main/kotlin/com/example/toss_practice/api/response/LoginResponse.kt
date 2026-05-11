package com.example.toss_practice.api.response

import java.util.UUID

data class LoginResponse(
    val accessToken: String,
    val refreshToken: String,
    val user: User,
) {
    data class User(
        val id: UUID,
        val email: String,
        val username: String,
    )
}
