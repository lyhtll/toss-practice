package com.example.toss_practice.infrastructure.persistence.jpa.repository

import com.example.toss_practice.domain.model.User
import com.example.toss_practice.domain.repository.UserRepository
import com.example.toss_practice.infrastructure.persistence.jpa.entity.toDomain
import com.example.toss_practice.infrastructure.persistence.jpa.entity.toEntity
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
class JpaUserRepository(
    private val jpaUserDao: JpaUserDao,
) : UserRepository {
    override fun save(user: User): User = jpaUserDao.save(user.toEntity()).toDomain()
    override fun findByEmail(email: String): User? = jpaUserDao.findByEmail(email)?.toDomain()
    override fun findById(id: UUID): User? = jpaUserDao.findById(id).orElse(null)?.toDomain()
    override fun existsByEmail(email: String): Boolean = jpaUserDao.existsByEmail(email)
}