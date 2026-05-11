package com.example.toss_practice.application.usecase

import com.example.toss_practice.application.command.RefreshCommand
import com.example.toss_practice.application.result.RefreshResult
import com.example.toss_practice.domain.exception.InvalidTokenException
import com.example.toss_practice.domain.repository.UserRepository
import com.example.toss_practice.domain.repository.findByIdOrThrow
import com.example.toss_practice.infrastructure.security.jwt.JwtParser
import com.example.toss_practice.infrastructure.security.jwt.JwtProvider
import com.example.toss_practice.infrastructure.security.jwt.JwtValidator
import com.example.toss_practice.infrastructure.security.jwt.RefreshTokenJtiStore
import org.springframework.security.oauth2.jwt.JwtException
import org.springframework.stereotype.Component

@Component
class RefreshUseCase(
    private val jwtProvider: JwtProvider,
    private val jwtParser: JwtParser,
    private val jwtValidator: JwtValidator,
    private val refreshTokenJtiStore: RefreshTokenJtiStore,
    private val userRepository: UserRepository,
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

        val user = userRepository.findByIdOrThrow(claims.userId)

        val accessToken = jwtProvider.generateAccessToken(user.id,user.role)
        val refreshToken = jwtProvider.generateRefreshToken(claims.userId)
        refreshTokenJtiStore.store(claims.userId, refreshToken.jti)

        return RefreshResult(
            accessToken = accessToken.value,
            refreshToken = refreshToken.value,
        )
    }
}