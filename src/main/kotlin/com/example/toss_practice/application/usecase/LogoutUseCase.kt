package com.example.toss_practice.application.usecase

import com.example.toss_practice.infrastructure.security.jwt.RefreshTokenJtiStore
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class LogoutUseCase(
    private val refreshTokenJtiStore: RefreshTokenJtiStore,
) {
    fun execute(userId: UUID) = refreshTokenJtiStore.delete(userId)
}