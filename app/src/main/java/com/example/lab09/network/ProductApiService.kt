package com.example.lab09dummyjson.network

import com.example.lab09dummyjson.model.ProductsResponse
import retrofit2.http.GET

interface ProductApiService {
    @GET("products")
    suspend fun getProducts(): ProductsResponse
}
