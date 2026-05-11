package com.example.toss_practice.infrastructure.security.jwt

import java.util.UUID

data class RefreshToken(val value: String, val jti: UUID)