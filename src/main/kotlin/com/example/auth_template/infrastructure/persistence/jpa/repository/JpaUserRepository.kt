package com.example.auth_template.infrastructure.persistence.jpa.repository

import com.example.auth_template.domain.exception.UserAlreadyExistsException
import com.example.auth_template.domain.model.User
import com.example.auth_template.domain.repository.UserRepository
import com.example.auth_template.infrastructure.persistence.jpa.entity.toDomain
import com.example.auth_template.infrastructure.persistence.jpa.entity.toEntity
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
class JpaUserRepository(
    private val jpaUserDao: JpaUserDao,
) : UserRepository {
    override fun save(user: User): User =
        try {
            jpaUserDao.save(user.toEntity()).toDomain()
        } catch (e: DataIntegrityViolationException) {
            throw UserAlreadyExistsException()
        }

    override fun findByEmail(email: String): User? = jpaUserDao.findByEmail(email)?.toDomain()
}