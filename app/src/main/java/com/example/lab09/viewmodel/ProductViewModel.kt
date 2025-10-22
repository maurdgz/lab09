package com.example.lab09dummyjson.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab09dummyjson.model.ProductModel
import com.example.lab09dummyjson.network.ProductApiService
import com.example.lab09dummyjson.network.RetrofitProvider
import com.example.lab09dummyjson.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    private val service = RetrofitProvider.retrofit.create(ProductApiService::class.java)
    private val repository = ProductRepository(service)

    private val _products = MutableStateFlow<List<ProductModel>>(emptyList())
    val products: StateFlow<List<ProductModel>> = _products

    fun loadProducts() {
        viewModelScope.launch {
            _products.value = repository.fetchProducts()
        }
    }
}
