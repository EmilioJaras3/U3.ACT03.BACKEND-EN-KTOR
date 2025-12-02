package com.example.domain.ports

import com.example.domain.models.Track

interface TrackRepository {
    fun findById(id: Int): Track?
    fun save(title: String, duration: Int, albumId: Int): Track?
    fun update(id: Int, title: String, duration: Int): Boolean
    fun delete(id: Int): Boolean
}
