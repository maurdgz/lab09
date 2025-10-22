package com.example.lab09.network

import com.example.lab09.model.PostModel
import retrofit2.http.GET
import retrofit2.http.Path

// Interfaz para definir los endpoints de la API (Punto 4 del Lab)
interface PostApiService {

    @GET("posts")
    // Función suspend para llamar asíncronamente a la lista de posts
    suspend fun getUserPosts(): List<PostModel>

    @GET("posts/{id}")
    // Función suspend para llamar asíncronamente un post por su ID
    suspend fun getUserPostById(@Path("id") id: Int): PostModel
}
