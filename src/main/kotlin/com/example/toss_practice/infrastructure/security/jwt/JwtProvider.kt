package com.example.toss_practice.infrastructure.security.jwt

import com.example.toss_practice.domain.model.UserRole
import org.springframework.security.oauth2.jose.jws.MacAlgorithm
import org.springframework.security.oauth2.jwt.JwsHeader
import org.springframework.security.oauth2.jwt.JwtClaimsSet
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.jwt.JwtEncoderParameters
import org.springframework.stereotype.Component
import java.time.Instant
import java.util.UUID

@Component
class JwtProvider(
    private val jwtEncoder: JwtEncoder,
    private val jwtProperties: JwtProperties,
) {
    fun generateAccessToken(userId: UUID,role: UserRole): AccessToken {
        val now = Instant.now()
        val value = jwtEncoder.encode(
            JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS256).build(),
                JwtClaimsSet.builder()
                    .subject(userId.toString())
                    .claim("type", JwtType.ACCESS.name)
                    .claim("role",role.name)
                    .issuedAt(now)
                    .expiresAt(now.plus(jwtProperties.accessTokenExpiry))
                    .build()
            )
        ).tokenValue
        return AccessToken(value)
    }

    fun generateRefreshToken(userId: UUID): RefreshToken {
        val now = Instant.now()
        val jti = UUID.randomUUID()
        val value = jwtEncoder.encode(
            JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS256).build(),
                JwtClaimsSet.builder()
                    .subject(userId.toString())
                    .claim("type", JwtType.REFRESH.name)
                    .issuedAt(now)
                    .expiresAt(now.plus(jwtProperties.refreshTokenExpiry))
                    .id(jti.toString())
                    .build()
            )
        ).tokenValue
        return RefreshToken(value, jti)
    }
}