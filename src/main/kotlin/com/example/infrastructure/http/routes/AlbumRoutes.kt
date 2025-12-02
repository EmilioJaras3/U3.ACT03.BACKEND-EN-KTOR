package com.example.infrastructure.http.routes

import com.example.infrastructure.Dependencies
import com.example.infrastructure.http.dtos.*
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.albumRoutes() {
    route("/api/albumes") {
        val repository = Dependencies.albumRepository

        post {
            val dto = call.receive<AlbumDto>()
            val album = repository.save(dto.title, dto.releaseYear, dto.artistId)
            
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
            val album = repository.findById(id)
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
            val updated = repository.update(id, dto.title, dto.releaseYear)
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
