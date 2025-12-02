package com.example.infrastructure

import com.example.domain.ports.ArtistRepository
import com.example.domain.ports.AlbumRepository
import com.example.domain.ports.TrackRepository
import com.example.infrastructure.persistence.repositories.ExposedArtistRepository
import com.example.infrastructure.persistence.repositories.ExposedAlbumRepository
import com.example.infrastructure.persistence.repositories.ExposedTrackRepository

object Dependencies {
    val artistRepository: ArtistRepository = ExposedArtistRepository()
    val albumRepository: AlbumRepository = ExposedAlbumRepository()
    val trackRepository: TrackRepository = ExposedTrackRepository()
}
