package com.example.auth_template.application

import com.example.auth_template.application.command.RegisterCommand
import com.example.auth_template.application.result.RegisterResult
import com.example.auth_template.domain.model.User
import com.example.auth_template.domain.service.UserService
import com.example.auth_template.infrastructure.security.jwt.JwtProvider
import com.example.auth_template.infrastructure.security.jwt.RefreshTokenJtiStore
import com.github.f4b6a3.uuid.UuidCreator
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component
import java.time.Instant

@Component
class RegisterUseCase(
    private val userService: UserService,
    private val passwordEncoder: PasswordEncoder,
    private val jwtProvider: JwtProvider,
    private val refreshTokenJtiStore: RefreshTokenJtiStore,
) {
    fun execute(command: RegisterCommand): RegisterResult {
        val now = Instant.now()
        val user = userService.create(
            User(
                id = UuidCreator.getTimeOrderedEpoch(),
                email = command.email,
                username = command.username,
                password = passwordEncoder.encode(command.password)
                    ?: error("Password encoding returned null"),
                createdAt = now,
                updatedAt = now,
            )
        )

        val accessToken = jwtProvider.generateAccessToken(user.id)
        val refreshToken = jwtProvider.generateRefreshToken(user.id)
        refreshTokenJtiStore.store(user.id, refreshToken.jti)

        return RegisterResult(
            accessToken = accessToken.value,
            refreshToken = refreshToken.value,
        )
    }
}