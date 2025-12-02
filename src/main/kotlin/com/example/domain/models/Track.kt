package com.example.domain.models

data class Track(
    val id: Int = 0,
    val title: String,
    val duration: Int,
    val albumId: Int
)
