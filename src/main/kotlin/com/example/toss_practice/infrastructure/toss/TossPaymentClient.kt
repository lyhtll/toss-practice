package com.example.toss_practice.infrastructure.toss

import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient

@Component
class TossPaymentClient(
    private val tossRestClient: RestClient,
) {
    fun confirm(paymentKey: String, orderId: String, amount: Int) {
        tossRestClient.post()
            .uri("/v1/payments/confirm")
            .body(TossConfirmRequest(paymentKey, orderId, amount))
            .retrieve()
            .toBodilessEntity()
    }
}

private data class TossConfirmRequest(
    val paymentKey: String,
    val orderId: String,
    val amount: Int,
)