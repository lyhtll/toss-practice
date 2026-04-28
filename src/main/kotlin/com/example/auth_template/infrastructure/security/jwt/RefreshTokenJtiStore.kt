package com.example.auth_template.infrastructure.security.jwt

import org.springframework.data.redis.core.StringRedisTemplate
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class RefreshTokenJtiStore(
    private val redisTemplate: StringRedisTemplate,
    private val jwtProperties: JwtProperties,
) {
    fun store(userId: UUID, jti: UUID) {
        redisTemplate.opsForValue().set(key(userId), jti.toString(), jwtProperties.refreshTokenExpiry)
    }

    fun getAndDelete(userId: UUID): UUID? =
        redisTemplate.opsForValue().getAndDelete(key(userId))?.let { UUID.fromString(it) }

    fun delete(userId: UUID) {
        redisTemplate.delete(key(userId))
    }

    private fun key(userId: UUID) = "$PREFIX$userId"

    companion object {
        private const val PREFIX = "refresh_token:"
    }
}