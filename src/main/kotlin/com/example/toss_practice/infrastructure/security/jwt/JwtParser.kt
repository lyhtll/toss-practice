package com.example.toss_practice.infrastructure.security.jwt

import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.jwt.JwtException
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class JwtParser(
    private val jwtDecoder: JwtDecoder,
) {
    fun extractClaims(token: String): JwtClaims {
        val jwt = jwtDecoder.decode(token)
        return JwtClaims(
            userId = UUID.fromString(jwt.subject),
            type = JwtType.valueOf(jwt.getClaim<String>("type").uppercase()),
            issuedAt = jwt.issuedAt ?: throw JwtException("JWT issuedAt is missing"),
            expiresAt = jwt.expiresAt ?: throw JwtException("JWT expiresAt is missing"),
            jti = jwt.id?.let { UUID.fromString(it) },
        )
    }
}