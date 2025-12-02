package com.example

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import com.example.infrastructure.http.routes.artistRoutes
import com.example.infrastructure.http.routes.albumRoutes
import com.example.infrastructure.http.routes.trackRoutes

fun Application.configureRouting() {
    routing {
        artistRoutes()
        albumRoutes()
        trackRoutes()
        get("/") {
            call.respondText("Hello World!")
        }
    }
}
