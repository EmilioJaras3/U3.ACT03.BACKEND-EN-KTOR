package com.example.domain.ports

import com.example.domain.models.Album

interface AlbumRepository {
    fun findById(id: Int): Album?
    fun save(title: String, releaseYear: Int, artistId: Int): Album?
    fun update(id: Int, title: String, releaseYear: Int): Boolean
    fun delete(id: Int): Boolean
}
