package com.example.infrastructure.persistence.entities

import org.jetbrains.exposed.dao.IntEntity
import org.jetbrains.exposed.dao.IntEntityClass
import org.jetbrains.exposed.dao.id.EntityID
import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.ReferenceOption
import org.jetbrains.exposed.sql.javatime.CurrentDateTime
import org.jetbrains.exposed.sql.javatime.datetime

object TracksTable : IntIdTable("tracks") {
    val title = varchar("title", 150)
    val duration = integer("duration")
    val albumId = reference("album_id", AlbumsTable, onDelete = ReferenceOption.CASCADE)
    val createdAt = datetime("created_at").defaultExpression(CurrentDateTime)
    val updatedAt = datetime("updated_at").defaultExpression(CurrentDateTime)
}

class TrackEntity(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<TrackEntity>(TracksTable)
    var title by TracksTable.title
    var duration by TracksTable.duration
    var album by AlbumEntity referencedOn TracksTable.albumId
    var createdAt by TracksTable.createdAt
    var updatedAt by TracksTable.updatedAt
}
