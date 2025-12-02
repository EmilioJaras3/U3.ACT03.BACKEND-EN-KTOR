package com.example.infrastructure.http.dtos

import kotlinx.serialization.Serializable

@Serializable
data class ArtistDto(val id: Int? = null, val name: String, val genre: String)

@Serializable
data class AlbumDto(val id: Int? = null, val title: String, val releaseYear: Int, val artistId: Int)

@Serializable
data class TrackDto(val id: Int? = null, val title: String, val duration: Int, val albumId: Int)

@Serializable
data class TrackResponse(val id: Int, val title: String, val duration: Int, val albumId: Int)

@Serializable
data class TrackSimpleResponse(val id: Int, val title: String, val duration: Int)

@Serializable
data class AlbumResponse(val id: Int, val title: String, val releaseYear: Int, val artistId: Int)

@Serializable
data class AlbumWithTracksResponse(val id: Int, val title: String, val tracks: List<TrackSimpleResponse>)

@Serializable
data class ArtistWithAlbumsResponse(val id: Int, val name: String, val genre: String, val albums: List<AlbumWithTracksResponse>)
