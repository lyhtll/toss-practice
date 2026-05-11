package com.example.toss_practice.infrastructure.security.jwt

import java.time.Instant
import java.util.UUID

data class JwtClaims(
    val userId: UUID,
    val type: JwtType,
    val issuedAt: Instant,
    val expiresAt: Instant,
    val jti: UUID? = null,
    )
