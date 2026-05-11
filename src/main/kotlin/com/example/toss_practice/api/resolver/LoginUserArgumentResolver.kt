package com.example.toss_practice.api.resolver

import com.example.toss_practice.api.annotation.LoginUser
import com.example.toss_practice.domain.exception.InvalidTokenException
import org.springframework.core.MethodParameter
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.stereotype.Component
import org.springframework.web.bind.support.WebDataBinderFactory
import org.springframework.web.context.request.NativeWebRequest
import org.springframework.web.method.support.HandlerMethodArgumentResolver
import org.springframework.web.method.support.ModelAndViewContainer
import java.util.UUID

@Component
class LoginUserArgumentResolver : HandlerMethodArgumentResolver {
    override fun supportsParameter(parameter: MethodParameter): Boolean =
        parameter.hasParameterAnnotation(LoginUser::class.java)

    override fun resolveArgument(
        parameter: MethodParameter,
        mavContainer: ModelAndViewContainer?,
        webRequest: NativeWebRequest,
        binderFactory: WebDataBinderFactory?,
    ): UUID {
        val jwt = SecurityContextHolder.getContext().authentication?.principal as? Jwt
            ?: throw InvalidTokenException()
        return runCatching { UUID.fromString(jwt.subject) }
            .getOrElse { throw InvalidTokenException() }
    }
}