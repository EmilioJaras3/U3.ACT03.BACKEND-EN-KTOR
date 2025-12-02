package com.example.domain.ports

import com.example.domain.models.Artist

interface ArtistRepository {
    fun findAll(): List<Artist>
    fun findById(id: Int): Artist?
    fun save(name: String, genre: String): Artist
    fun update(id: Int, name: String, genre: String): Boolean
    fun delete(id: Int): Boolean
}
