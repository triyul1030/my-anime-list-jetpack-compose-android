package com.dicoding.jetpackcompose.myanimelist.model

data class Anime (
    val id: String,
    val name: String,
    val genre: String,
    val synopsis: String,
    val imageUrl: String,
    val isFavorite: Boolean = false
)