package com.example.toss_practice.infrastructure.security.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.invoke
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter
import org.springframework.security.web.AuthenticationEntryPoint
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.access.AccessDeniedHandler

@Configuration
class SecurityConfig(
    private val jsonAuthenticationEntryPoint: AuthenticationEntryPoint,
    private val jsonAccessDeniedHandler: AccessDeniedHandler,
    private val jwtDecoder: JwtDecoder,
) {
    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http {
            csrf { disable() }
            sessionManagement { sessionCreationPolicy = SessionCreationPolicy.STATELESS }
            authorizeHttpRequests {
//                authorize("/api/v1/users/register", permitAll)
//                authorize("/api/v1/auth/login", permitAll)
//                authorize("/api/v1/auth/refresh", permitAll)
//                authorize("/swagger-ui/**", permitAll)
//                authorize("/swagger-ui.html", permitAll)
//                authorize("/v3/api-docs/**", permitAll)
//                authorize(HttpMethod.GET, "/api/v1/products/**", authenticated)
//                authorize(HttpMethod.POST, "/api/v1/products", hasRole("ADMIN"))
                authorize(anyRequest, permitAll)
            }
            oauth2ResourceServer {
                jwt {
                    jwtDecoder = this@SecurityConfig.jwtDecoder
                    jwtAuthenticationConverter = jwtAuthenticationConverter() }
            }
            exceptionHandling {
                authenticationEntryPoint = jsonAuthenticationEntryPoint
                accessDeniedHandler = jsonAccessDeniedHandler
            }
        }
        return http.build()
    }

    @Bean
    fun jwtAuthenticationConverter(): JwtAuthenticationConverter {
        val converter = JwtAuthenticationConverter()
        converter.setJwtGrantedAuthoritiesConverter { jwt ->
            val role = jwt.getClaimAsString("role")
                ?: return@setJwtGrantedAuthoritiesConverter emptyList()
            listOf(SimpleGrantedAuthority("ROLE_$role"))
        }
        return converter
    }

    @Bean
    fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()
}