package com.example.lab09.model

import com.google.gson.annotations.SerializedName

// Modelo de datos para mapear el JSON del endpoint /posts
data class PostModel(
    @SerializedName("userId") val userId: Int,
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("body") val body: String,
    // Estos campos son opcionales y pueden venir del mock, los mantenemos por compatibilidad.
    @SerializedName("link") val link: String? = null,
    @SerializedName("comment_count") val commentCount: Int? = null
)
