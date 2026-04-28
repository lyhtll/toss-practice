package com.example.auth_template.api.request

import jakarta.validation.constraints.NotBlank

data class RefreshRequest(
    @field:NotBlank(message = "Refresh token must not be blank")
    val refreshToken: String,
)
