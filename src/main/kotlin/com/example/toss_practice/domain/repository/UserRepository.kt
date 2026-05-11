package com.example.toss_practice.domain.repository

import com.example.toss_practice.domain.exception.UserNotFoundException
import com.example.toss_practice.domain.model.User
import java.util.UUID

interface UserRepository {
    fun save(user: User): User
    fun findByEmail(email: String): User?
    fun findById(id: UUID): User?
    fun existsByEmail(email: String): Boolean
}

fun UserRepository.findByIdOrThrow(id: UUID): User =
    findById(id) ?: throw UserNotFoundException()