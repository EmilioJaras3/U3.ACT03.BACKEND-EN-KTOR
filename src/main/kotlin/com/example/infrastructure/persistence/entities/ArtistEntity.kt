package com.example.infrastructure.persistence.entities

import org.jetbrains.exposed.dao.IntEntity
import org.jetbrains.exposed.dao.IntEntityClass
import org.jetbrains.exposed.dao.id.EntityID
import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.javatime.CurrentDateTime
import org.jetbrains.exposed.sql.javatime.datetime

object ArtistsTable : IntIdTable("artistas") {
    val name = varchar("name", 100)
    val genre = varchar("genre", 50)
    val createdAt = datetime("created_at").defaultExpression(CurrentDateTime)
    val updatedAt = datetime("updated_at").defaultExpression(CurrentDateTime)
}

class ArtistEntity(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<ArtistEntity>(ArtistsTable)
    var name by ArtistsTable.name
    var genre by ArtistsTable.genre
    var createdAt by ArtistsTable.createdAt
    var updatedAt by ArtistsTable.updatedAt
    val albums by AlbumEntity referrersOn AlbumsTable.artistId
}
