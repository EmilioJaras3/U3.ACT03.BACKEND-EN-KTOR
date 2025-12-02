package com.example.infrastructure.http.routes

import com.example.infrastructure.Dependencies
import com.example.infrastructure.http.dtos.*
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.trackRoutes() {
    route("/api/tracks") {
        val repository = Dependencies.trackRepository

        post {
            val dto = call.receive<TrackDto>()
            val track = repository.save(dto.title, dto.duration, dto.albumId)
            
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
            val track = repository.findById(id)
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
            val updated = repository.update(id, dto.title, dto.duration)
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
