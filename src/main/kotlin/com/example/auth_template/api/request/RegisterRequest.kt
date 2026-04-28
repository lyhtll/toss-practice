package com.example.auth_template.api.request

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class RegisterRequest(
    @field:Email(message = "Invalid email format")
    @field:NotBlank(message = "Email must not be blank")
    val email: String,
    @field:NotBlank(message = "Username must not be blank")
    @field:Size(min = 4, max = 20, message = "Username must be between 4 and 20 characters")
    val username: String,
    @field:NotBlank(message = "Password must not be blank")
    @field:Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters")
    val password: String,
)
