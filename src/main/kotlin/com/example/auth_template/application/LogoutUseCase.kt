package com.example.auth_template.application

import com.example.auth_template.infrastructure.security.jwt.RefreshTokenJtiStore
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class LogoutUseCase(
    private val refreshTokenJtiStore: RefreshTokenJtiStore,
) {
    fun execute(userId: UUID) = refreshTokenJtiStore.delete(userId)
}