package com.example.auth_template.domain.repository

import com.example.auth_template.domain.model.User

interface UserRepository {
    fun save(user: User): User
    fun findByEmail(email: String): User?
}