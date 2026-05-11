package com.example.toss_practice.application.usecase

import com.example.toss_practice.application.command.RegisterCommand
import com.example.toss_practice.application.result.RegisterResult
import com.example.toss_practice.domain.model.User
import com.example.toss_practice.domain.model.UserRole
import com.example.toss_practice.domain.service.UserService
import com.example.toss_practice.infrastructure.security.jwt.JwtProvider
import com.example.toss_practice.infrastructure.security.jwt.RefreshTokenJtiStore
import com.github.f4b6a3.uuid.UuidCreator
import jakarta.transaction.Transactional
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component
import java.time.Instant

@Component
@Transactional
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
                role = UserRole.USER,
                createdAt = now,
                updatedAt = now,
            )
        )

        val accessToken = jwtProvider.generateAccessToken(user.id,user.role)
        val refreshToken = jwtProvider.generateRefreshToken(user.id)
        refreshTokenJtiStore.store(user.id, refreshToken.jti)

        return RegisterResult(
            accessToken = accessToken.value,
            refreshToken = refreshToken.value,
        )
    }
}