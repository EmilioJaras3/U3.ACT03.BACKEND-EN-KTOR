package com.example.domain.models

data class Album(
    val id: Int = 0,
    val title: String,
    val releaseYear: Int,
    val artistId: Int,
    val tracks: List<Track> = emptyList()
)
