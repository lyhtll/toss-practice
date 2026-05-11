package com.example.toss_practice.api.controller

import com.example.toss_practice.api.annotation.LoginUser
import com.example.toss_practice.api.request.LoginRequest
import com.example.toss_practice.api.request.RefreshRequest
import com.example.toss_practice.api.response.LoginResponse
import com.example.toss_practice.api.response.RefreshResponse
import com.example.toss_practice.application.usecase.LoginUseCase
import com.example.toss_practice.application.usecase.LogoutUseCase
import com.example.toss_practice.application.usecase.RefreshUseCase
import com.example.toss_practice.application.command.LoginCommand
import com.example.toss_practice.application.command.RefreshCommand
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
        val command = LoginCommand(email = request.email, password = request.password)
        val result = loginUseCase.execute(command)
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
        val command = RefreshCommand(refreshToken = request.refreshToken)
        val result = refreshUseCase.execute(command)
        return RefreshResponse(accessToken = result.accessToken, refreshToken = result.refreshToken)
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PostMapping("/logout")
    fun logout(
        @LoginUser userId: UUID,
    ) = logoutUseCase.execute(userId)
}
