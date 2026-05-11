package com.example.toss_practice.api.controller

import com.example.toss_practice.api.request.RegisterRequest
import com.example.toss_practice.api.response.RegisterResponse
import com.example.toss_practice.application.usecase.RegisterUseCase
import com.example.toss_practice.application.command.RegisterCommand
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/users")
class UserController(
    private val registerUseCase: RegisterUseCase,
) {
    @PostMapping("/register")
    fun register(
        @Valid @RequestBody request: RegisterRequest,
    ): RegisterResponse {
        val command = RegisterCommand(email = request.email, username = request.username, password = request.password)
        val result = registerUseCase.execute(command)
        return RegisterResponse(accessToken = result.accessToken, refreshToken = result.refreshToken)
    }
}
