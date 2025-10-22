package com.example.lab09dummyjson.repository

import com.example.lab09dummyjson.network.ProductApiService

class ProductRepository(private val api: ProductApiService) {
    suspend fun fetchProducts() = api.getProducts().products
}
