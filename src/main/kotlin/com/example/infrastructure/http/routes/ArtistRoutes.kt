package com.example.infrastructure.http.routes

import com.example.infrastructure.Dependencies
import com.example.infrastructure.http.dtos.*
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.artistRoutes() {
    route("/api/artistas") {
        val repository = Dependencies.artistRepository

        post {
            val dto = call.receive<ArtistDto>()
            val artist = repository.save(dto.name, dto.genre)
            call.respond(HttpStatusCode.Created, mapOf("id" to artist.id))
        }

        get("/{id}") {
            val idStr = call.parameters["id"]
            val id = idStr?.toIntOrNull()
            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                return@get
            }
            
            val artist = repository.findById(id)
            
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
            val updated = repository.update(id, dto.name, dto.genre)
            if (updated) call.respond(HttpStatusCode.OK) else call.respond(HttpStatusCode.NotFound)
        }

        delete("/{id}") {
            val idStr = call.parameters["id"]
            val id = idStr?.toIntOrNull()
            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                return@delete
            }
            val deleted = repository.delete(id)
            if (deleted) call.respond(HttpStatusCode.OK) else call.respond(HttpStatusCode.NotFound)
        }
    }
}
