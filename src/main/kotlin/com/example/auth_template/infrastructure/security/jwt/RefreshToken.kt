package com.example.auth_template.infrastructure.security.jwt

import java.util.UUID

data class RefreshToken(val value: String, val jti: UUID)