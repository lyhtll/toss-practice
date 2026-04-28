package com.example.auth_template.infrastructure.security.jwt

import org.springframework.security.oauth2.jwt.JwtException
import org.springframework.stereotype.Component

@Component
class JwtValidator {
    fun validateAccess(claims: JwtClaims) {
        if (claims.type != JwtType.ACCESS) throw JwtException("token type must be ACCESS")
    }

    fun validateRefresh(claims: JwtClaims) {
        if (claims.type != JwtType.REFRESH) throw JwtException("token type must be REFRESH")
    }
}