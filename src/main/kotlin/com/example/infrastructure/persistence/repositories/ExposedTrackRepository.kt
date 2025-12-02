package com.example.infrastructure.persistence.repositories

import com.example.domain.models.Track
import com.example.domain.ports.TrackRepository
import com.example.infrastructure.persistence.entities.AlbumEntity
import com.example.infrastructure.persistence.entities.TrackEntity
import org.jetbrains.exposed.sql.transactions.transaction

class ExposedTrackRepository : TrackRepository {
    override fun findById(id: Int): Track? = transaction {
        TrackEntity.findById(id)?.toDomain()
    }

    override fun save(title: String, duration: Int, albumId: Int): Track? = transaction {
        val album = AlbumEntity.findById(albumId) ?: return@transaction null
        TrackEntity.new {
            this.title = title
            this.duration = duration
            this.album = album
        }.toDomain()
    }

    override fun update(id: Int, title: String, duration: Int): Boolean = transaction {
        TrackEntity.findById(id)?.apply {
            this.title = title
            this.duration = duration
        } != null
    }

    override fun delete(id: Int): Boolean = transaction {
        TrackEntity.findById(id)?.let {
            it.delete()
            true
        } ?: false
    }

    private fun TrackEntity.toDomain(): Track {
        return Track(
            id = this.id.value,
            title = this.title,
            duration = this.duration,
            albumId = this.album.id.value
        )
    }
}
