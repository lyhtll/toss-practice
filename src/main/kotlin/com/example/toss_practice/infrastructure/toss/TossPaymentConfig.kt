package com.example.toss_practice.infrastructure.toss

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.client.RestClient
import java.util.Base64

@Configuration
class TossPaymentConfig (
    @Value("\${toss.secret-key}") private val secretKey: String,
    @Value("\${toss.base-url}") private val baseUrl: String,
){
    @Bean
    fun tossRestClient(): RestClient {
        val encoded = Base64.getEncoder().encodeToString("$secretKey:".toByteArray())
        return RestClient.builder()
            .baseUrl(baseUrl)
            .defaultHeader("Authorization", "Basic $encoded")
            .defaultHeader("Content-Type", "application/json")
            .build()
    }
}