package com.example.lab09dummyjson.model

data class ProductModel(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String
)

data class ProductsResponse(
    val products: List<ProductModel>
)
