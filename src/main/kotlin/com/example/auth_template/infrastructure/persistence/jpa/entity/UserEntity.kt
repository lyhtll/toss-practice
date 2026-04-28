package com.example.auth_template.infrastructure.persistence.jpa.entity

import com.example.auth_template.domain.model.User
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "users")
class UserEntity (
    id: UUID,
    createdAt: Instant,
    updatedAt: Instant,
    @Column(nullable = false, unique = true)
    var email: String,
    @Column(nullable = false)
    var username: String,
    @Column(nullable = false)
    var password: String,
): BaseEntity(
    id = id,
    createdAt = createdAt,
    updatedAt = updatedAt,
)

fun UserEntity.toDomain(): User =
    User(
        id = id,
        email = email,
        username = username,
        password = password,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )

fun User.toEntity(): UserEntity =
    UserEntity(
        id = id,
        email = email,
        username = username,
        password = password,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )