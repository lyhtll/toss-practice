package com.example.toss_practice.domain.model

import java.time.Instant
import java.util.UUID

class User(
    val id: UUID,
    val email: String,
    val username: String,
    val password: String,
    val role: UserRole,
    val createdAt: Instant,
    val updatedAt: Instant,
)
