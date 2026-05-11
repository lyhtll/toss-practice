package com.example.toss_practice.infrastructure.persistence.jpa.repository

import com.example.toss_practice.infrastructure.persistence.jpa.entity.ProductEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface JpaProductDao : JpaRepository<ProductEntity, UUID>