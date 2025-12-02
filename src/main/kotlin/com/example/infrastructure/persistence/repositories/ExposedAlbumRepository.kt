package com.example.infrastructure.persistence.repositories

import com.example.domain.models.Album
import com.example.domain.ports.AlbumRepository
import com.example.infrastructure.persistence.entities.AlbumEntity
import com.example.infrastructure.persistence.entities.ArtistEntity
import org.jetbrains.exposed.sql.transactions.transaction

class ExposedAlbumRepository : AlbumRepository {
    override fun findById(id: Int): Album? = transaction {
        AlbumEntity.findById(id)?.toDomain()
    }

    override fun save(title: String, releaseYear: Int, artistId: Int): Album? = transaction {
        val artist = ArtistEntity.findById(artistId) ?: return@transaction null
        AlbumEntity.new {
            this.title = title
            this.releaseYear = releaseYear
            this.artist = artist
        }.toDomain()
    }

    override fun update(id: Int, title: String, releaseYear: Int): Boolean = transaction {
        AlbumEntity.findById(id)?.apply {
            this.title = title
            this.releaseYear = releaseYear
        } != null
    }

    override fun delete(id: Int): Boolean = transaction {
        AlbumEntity.findById(id)?.let {
            it.delete()
            true
        } ?: false
    }

    private fun AlbumEntity.toDomain(): Album {
        return Album(
            id = this.id.value,
            title = this.title,
            releaseYear = this.releaseYear,
            artistId = this.artist.id.value
        )
    }
}
