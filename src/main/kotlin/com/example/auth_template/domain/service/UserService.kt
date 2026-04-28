package com.example.auth_template.domain.service

import com.example.auth_template.domain.model.User
import com.example.auth_template.domain.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository,
) {
    fun create(user: User): User = userRepository.save(user)
}