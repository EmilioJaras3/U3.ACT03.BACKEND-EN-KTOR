package com.example

import io.ktor.server.application.*
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction
import com.example.infrastructure.persistence.entities.ArtistsTable
import com.example.infrastructure.persistence.entities.AlbumsTable
import com.example.infrastructure.persistence.entities.TracksTable

fun Application.configureDatabases() {
    val database = Database.connect(
        url = "jdbc:postgresql://localhost:5432/music_catalog",
        user = "postgres",
        driver = "org.postgresql.Driver",
        password = "emico3110"
    )
    transaction(database) {
        SchemaUtils.create(ArtistsTable, AlbumsTable, TracksTable)
    }
}
