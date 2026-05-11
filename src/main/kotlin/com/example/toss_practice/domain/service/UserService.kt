package com.example.toss_practice.domain.service

import com.example.toss_practice.domain.exception.UserAlreadyExistsException
import com.example.toss_practice.domain.model.User
import com.example.toss_practice.domain.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository,
) {
    fun create(user: User): User {
        if (userRepository.existsByEmail(user.email)) {
            throw UserAlreadyExistsException()
        }
        return userRepository.save(user)
    }
}