package com.example.auth_template.infrastructure.persistence.jpa.repository

import com.example.auth_template.infrastructure.persistence.jpa.entity.UserEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface JpaUserDao : JpaRepository<UserEntity, UUID> {
    fun findByEmail(email: String): UserEntity?
}