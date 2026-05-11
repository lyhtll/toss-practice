package com.example.toss_practice.infrastructure.persistence.jpa.entity

import jakarta.persistence.Column
import jakarta.persistence.Id
import jakarta.persistence.MappedSuperclass
import java.time.Instant
import java.util.UUID

@MappedSuperclass
abstract class BaseEntity(
    @Id
    @Column(columnDefinition = "uuid")
    val id: UUID,
    @Column(nullable = false, updatable = false)
    val createdAt: Instant,
    @Column(nullable = false)
    var updatedAt: Instant,
)
