package com.example.toss_practice.api.controller

import com.example.toss_practice.api.request.CreateProductRequest
import com.example.toss_practice.api.response.ProductResponse
import com.example.toss_practice.application.command.CreateProductCommand
import com.example.toss_practice.application.query.GetProductQuery
import com.example.toss_practice.application.usecase.CreateProductUseCase
import com.example.toss_practice.application.usecase.GetProductListUseCase
import com.example.toss_practice.application.usecase.GetProductUseCase
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/v1/products")
class ProductController(
    private val getProductListUseCase: GetProductListUseCase,
    private val getProductUseCase: GetProductUseCase,
    private val createProductUseCase: CreateProductUseCase,
) {
    @GetMapping
    fun getProductList(): List<ProductResponse> =
        getProductListUseCase.execute().map { ProductResponse(it) }

    @GetMapping("/{id}")
    fun getProduct(@PathVariable id: UUID): ProductResponse =
        ProductResponse(getProductUseCase.execute(GetProductQuery(id)))

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createProduct(@RequestBody request: CreateProductRequest): ProductResponse {
        val command = CreateProductCommand(name = request.name, price = request.price, stock = request.stock)
        return ProductResponse(createProductUseCase.execute(command))
    }
}
