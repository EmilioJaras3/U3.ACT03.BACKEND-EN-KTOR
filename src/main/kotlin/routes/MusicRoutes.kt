package com.example.routes

import com.example.domain.ports.ArtistRepository
import com.example.domain.ports.AlbumRepository
import com.example.domain.ports.TrackRepository
import com.example.infrastructure.persistence.repositories.ExposedArtistRepository
import com.example.infrastructure.persistence.repositories.ExposedAlbumRepository
import com.example.infrastructure.persistence.repositories.ExposedTrackRepository
import com.example.infrastructure.http.dtos.*
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

val artistRepository: ArtistRepository = ExposedArtistRepository()
val albumRepository: AlbumRepository = ExposedAlbumRepository()
val trackRepository: TrackRepository = ExposedTrackRepository()

fun Route.musicRoutes() {
    route("/api") {
        // Artists
        route("/artistas") {
            post {
                val dto = call.receive<ArtistDto>()
                val artist = artistRepository.save(dto.name, dto.genre)
                call.respond(HttpStatusCode.Created, mapOf("id" to artist.id))
            }

            get("/{id}") {
                val idStr = call.parameters["id"]
                val id = idStr?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@get
                }
                
                val artist = artistRepository.findById(id)
                
                if (artist != null) {
                    val response = ArtistWithAlbumsResponse(
                        id = artist.id,
                        name = artist.name,
                        genre = artist.genre,
                        albums = artist.albums.map { album ->
                            AlbumWithTracksResponse(
                                id = album.id,
                                title = album.title,
                                tracks = album.tracks.map { track ->
                                    TrackSimpleResponse(
                                        id = track.id,
                                        title = track.title,
                                        duration = track.duration
                                    )
                                }
                            )
                        }
                    )
                    call.respond(response)
                } else {
                    call.respond(HttpStatusCode.NotFound)
                }
            }

            put("/{id}") {
                val idStr = call.parameters["id"]
                val id = idStr?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@put
                }
                val dto = call.receive<ArtistDto>()
                val updated = artistRepository.update(id, dto.name, dto.genre)
                if (updated) call.respond(HttpStatusCode.OK) else call.respond(HttpStatusCode.NotFound)
            }

            delete("/{id}") {
                val idStr = call.parameters["id"]
                val id = idStr?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@delete
                }
                val deleted = artistRepository.delete(id)
                if (deleted) call.respond(HttpStatusCode.OK) else call.respond(HttpStatusCode.NotFound)
            }
        }

        // Albums
        route("/albumes") {
            post {
                val dto = call.receive<AlbumDto>()
                val album = albumRepository.save(dto.title, dto.releaseYear, dto.artistId)
                
                if (album != null) {
                    call.respond(HttpStatusCode.Created, mapOf("id" to album.id))
                } else {
                    call.respond(HttpStatusCode.NotFound, "Artist not found")
                }
            }

            get("/{id}") {
                val idStr = call.parameters["id"]
                val id = idStr?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@get
                }
                val album = albumRepository.findById(id)
                if (album != null) {
                    val response = AlbumResponse(
                        id = album.id,
                        title = album.title,
                        releaseYear = album.releaseYear,
                        artistId = album.artistId
                    )
                    call.respond(response)
                } else {
                    call.respond(HttpStatusCode.NotFound)
                }
            }

            put("/{id}") {
                val idStr = call.parameters["id"]
                val id = idStr?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@put
                }
                val dto = call.receive<AlbumDto>()
                val updated = albumRepository.update(id, dto.title, dto.releaseYear)
                if (updated) call.respond(HttpStatusCode.OK) else call.respond(HttpStatusCode.NotFound)
            }

            delete("/{id}") {
                val idStr = call.parameters["id"]
                val id = idStr?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@delete
                }
                val deleted = albumRepository.delete(id)
                if (deleted) call.respond(HttpStatusCode.OK) else call.respond(HttpStatusCode.NotFound)
            }
        }

        // Tracks
        route("/tracks") {
            post {
                val dto = call.receive<TrackDto>()
                val track = trackRepository.save(dto.title, dto.duration, dto.albumId)
                
                if (track != null) {
                    call.respond(HttpStatusCode.Created, mapOf("id" to track.id))
                } else {
                    call.respond(HttpStatusCode.NotFound, "Album not found")
                }
            }

            get("/{id}") {
                val idStr = call.parameters["id"]
                val id = idStr?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@get
                }
                val track = trackRepository.findById(id)
                if (track != null) {
                    val response = TrackResponse(
                        id = track.id,
                        title = track.title,
                        duration = track.duration,
                        albumId = track.albumId
                    )
                    call.respond(response)
                } else {
                    call.respond(HttpStatusCode.NotFound)
                }
            }

            put("/{id}") {
                val idStr = call.parameters["id"]
                val id = idStr?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@put
                }
                val dto = call.receive<TrackDto>()
                val updated = trackRepository.update(id, dto.title, dto.duration)
                if (updated) call.respond(HttpStatusCode.OK) else call.respond(HttpStatusCode.NotFound)
            }

            delete("/{id}") {
                val idStr = call.parameters["id"]
                val id = idStr?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@delete
                }
                val deleted = trackRepository.delete(id)
                if (deleted) call.respond(HttpStatusCode.OK) else call.respond(HttpStatusCode.NotFound)
            }
        }
    }
}
