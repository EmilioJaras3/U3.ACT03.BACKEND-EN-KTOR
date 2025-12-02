package com.example.infrastructure.persistence.repositories

import com.example.domain.models.Artist
import com.example.domain.models.Album
import com.example.domain.models.Track
import com.example.domain.ports.ArtistRepository
import com.example.infrastructure.persistence.entities.ArtistEntity
import org.jetbrains.exposed.sql.transactions.transaction

class ExposedArtistRepository : ArtistRepository {
    override fun findAll(): List<Artist> = transaction {
        ArtistEntity.all().map { it.toDomain() }
    }

    override fun findById(id: Int): Artist? = transaction {
        ArtistEntity.findById(id)?.toDomain()
    }

    override fun save(name: String, genre: String): Artist = transaction {
        ArtistEntity.new {
            this.name = name
            this.genre = genre
        }.toDomain()
    }

    override fun update(id: Int, name: String, genre: String): Boolean = transaction {
        ArtistEntity.findById(id)?.apply {
            this.name = name
            this.genre = genre
        } != null
    }

    override fun delete(id: Int): Boolean = transaction {
        ArtistEntity.findById(id)?.let {
            it.delete()
            true
        } ?: false
    }

    private fun ArtistEntity.toDomain(): Artist {
        return Artist(
            id = this.id.value,
            name = this.name,
            genre = this.genre,
            albums = this.albums.map { it.toDomain() }
        )
    }

    private fun com.example.infrastructure.persistence.entities.AlbumEntity.toDomain(): Album {
        return Album(
            id = this.id.value,
            title = this.title,
            releaseYear = this.releaseYear,
            artistId = this.artist.id.value,
            tracks = this.tracks.map { it.toDomain() }
        )
    }

    private fun com.example.infrastructure.persistence.entities.TrackEntity.toDomain(): Track {
        return Track(
            id = this.id.value,
            title = this.title,
            duration = this.duration,
            albumId = this.album.id.value
        )
    }
}
