package com.example.domain.models

data class Artist(
    val id: Int = 0,
    val name: String,
    val genre: String,
    val albums: List<Album> = emptyList()
)
