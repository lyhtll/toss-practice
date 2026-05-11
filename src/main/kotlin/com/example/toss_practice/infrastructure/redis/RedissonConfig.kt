package com.example.toss_practice.infrastructure.redis

import org.redisson.api.RedissonClient
import org.redisson.config.Config
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RedissonConfig {
    @Bean
    fun redissonClient(): RedissonClient {
        val config = Config()
        config.useSingleServer().address = "redis://localhost:6379" // yml에 redis host/port 맞추기
        return org.redisson.Redisson.create(config)
    }
}