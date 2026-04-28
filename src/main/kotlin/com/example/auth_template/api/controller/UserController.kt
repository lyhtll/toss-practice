package com.example.auth_template.api.controller

import com.example.auth_template.api.request.RegisterRequest
import com.example.auth_template.api.response.RegisterResponse
import com.example.auth_template.application.RegisterUseCase
import com.example.auth_template.application.command.RegisterCommand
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
        val result = registerUseCase.execute(
            RegisterCommand(email = request.email, username = request.username, password = request.password)
        )
        return RegisterResponse(accessToken = result.accessToken, refreshToken = result.refreshToken)
    }
}
