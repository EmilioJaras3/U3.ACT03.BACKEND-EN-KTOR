package com.example.infrastructure.persistence.entities

import org.jetbrains.exposed.dao.IntEntity
import org.jetbrains.exposed.dao.IntEntityClass
import org.jetbrains.exposed.dao.id.EntityID
import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.ReferenceOption
import org.jetbrains.exposed.sql.javatime.CurrentDateTime
import org.jetbrains.exposed.sql.javatime.datetime

object AlbumsTable : IntIdTable("albumes") {
    val title = varchar("title", 150)
    val releaseYear = integer("release_year")
    val artistId = reference("artist_id", ArtistsTable, onDelete = ReferenceOption.CASCADE)
    val createdAt = datetime("created_at").defaultExpression(CurrentDateTime)
    val updatedAt = datetime("updated_at").defaultExpression(CurrentDateTime)
}

class AlbumEntity(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<AlbumEntity>(AlbumsTable)
    var title by AlbumsTable.title
    var releaseYear by AlbumsTable.releaseYear
    var artist by ArtistEntity referencedOn AlbumsTable.artistId
    var createdAt by AlbumsTable.createdAt
    var updatedAt by AlbumsTable.updatedAt
    val tracks by TrackEntity referrersOn TracksTable.albumId
}
