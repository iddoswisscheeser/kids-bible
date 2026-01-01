package com.kidsbible.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "chapters",
    foreignKeys = [
        ForeignKey(
            entity = Book::class,
            parentColumns = ["book_number"],
            childColumns = ["book_number"]
        )
    ],
    indices = [Index(value = ["book_number", "chapter_number"], unique = true)]
)
data class Chapter(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val book_number: Int,
    val chapter_number: Int,
    val verse_count: Int
)
