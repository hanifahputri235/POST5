package com.example.prak5

data class Post(
    val username: String,
    val caption: String,
    val imageResId: Int? = null, // untuk gambar dari drawable
    val imageUri: String? = null // untuk gambar dari galeri
)
