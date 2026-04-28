package com.example.auth_template.api.controller

import com.example.auth_template.api.annotation.LoginUser
import com.example.auth_template.api.request.LoginRequest
import com.example.auth_template.api.request.RefreshRequest
import com.example.auth_template.api.response.LoginResponse
import com.example.auth_template.api.response.RefreshResponse
import com.example.auth_template.application.LoginUseCase
import com.example.auth_template.application.LogoutUseCase
import com.example.auth_template.application.RefreshUseCase
import com.example.auth_template.application.command.LoginCommand
import com.example.auth_template.application.command.RefreshCommand
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/v1/auth")
class AuthController(
    private val loginUseCase: LoginUseCase,
    private val refreshUseCase: RefreshUseCase,
    private val logoutUseCase: LogoutUseCase,
) {
    @PostMapping("/login")
    fun login(
        @Valid @RequestBody request: LoginRequest,
    ): LoginResponse {
        val result = loginUseCase.execute(LoginCommand(email = request.email, password = request.password))
        return LoginResponse(
            accessToken = result.accessToken,
            refreshToken = result.refreshToken,
            user = LoginResponse.User(id = result.userId, email = result.email, username = result.username),
        )
    }

    @PostMapping("/refresh")
    fun refresh(
        @Valid @RequestBody request: RefreshRequest,
    ): RefreshResponse {
        val result = refreshUseCase.execute(RefreshCommand(refreshToken = request.refreshToken))
        return RefreshResponse(accessToken = result.accessToken, refreshToken = result.refreshToken)
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PostMapping("/logout")
    fun logout(
        @LoginUser userId: UUID,
    ) = logoutUseCase.execute(userId)
}
