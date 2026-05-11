package com.example.toss_practice.application.usecase

import com.example.toss_practice.application.command.LoginCommand
import com.example.toss_practice.application.result.LoginResult
import com.example.toss_practice.domain.exception.InvalidCredentialsException
import com.example.toss_practice.domain.exception.UserNotFoundException
import com.example.toss_practice.domain.repository.UserRepository
import com.example.toss_practice.infrastructure.security.jwt.JwtProvider
import com.example.toss_practice.infrastructure.security.jwt.RefreshTokenJtiStore
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component

@Component
class LoginUseCase(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtProvider: JwtProvider,
    private val refreshTokenJtiStore: RefreshTokenJtiStore,
) {
    fun execute(command: LoginCommand): LoginResult {
        val user = userRepository.findByEmail(command.email)
            ?: throw UserNotFoundException()

        if (!passwordEncoder.matches(command.password, user.password)) {
            throw InvalidCredentialsException()
        }

        val accessToken = jwtProvider.generateAccessToken(user.id,user.role)
        val refreshToken = jwtProvider.generateRefreshToken(user.id)
        refreshTokenJtiStore.store(user.id, refreshToken.jti)

        return LoginResult(
            accessToken = accessToken.value,
            refreshToken = refreshToken.value,
            userId = user.id,
            email = user.email,
            username = user.username,
        )
    }
}