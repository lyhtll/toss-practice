package com.example.auth_template.application

import com.example.auth_template.application.command.RefreshCommand
import com.example.auth_template.application.result.RefreshResult
import com.example.auth_template.domain.exception.InvalidTokenException
import com.example.auth_template.infrastructure.security.jwt.JwtParser
import com.example.auth_template.infrastructure.security.jwt.JwtProvider
import com.example.auth_template.infrastructure.security.jwt.JwtValidator
import com.example.auth_template.infrastructure.security.jwt.RefreshTokenJtiStore
import org.springframework.security.oauth2.jwt.JwtException
import org.springframework.stereotype.Component

@Component
class RefreshUseCase(
    private val jwtProvider: JwtProvider,
    private val jwtParser: JwtParser,
    private val jwtValidator: JwtValidator,
    private val refreshTokenJtiStore: RefreshTokenJtiStore,
) {
    fun execute(command: RefreshCommand): RefreshResult {
        val claims = try {
            jwtParser.extractClaims(command.refreshToken).also { jwtValidator.validateRefresh(it) }
        } catch (_: JwtException) {
            throw InvalidTokenException()
        }

        val tokenJti = claims.jti ?: throw InvalidTokenException()
        val storedJti = refreshTokenJtiStore.getAndDelete(claims.userId)
            ?: throw InvalidTokenException()

        if (storedJti != tokenJti) throw InvalidTokenException()

        val accessToken = jwtProvider.generateAccessToken(claims.userId)
        val refreshToken = jwtProvider.generateRefreshToken(claims.userId)
        refreshTokenJtiStore.store(claims.userId, refreshToken.jti)

        return RefreshResult(
            accessToken = accessToken.value,
            refreshToken = refreshToken.value,
        )
    }
}