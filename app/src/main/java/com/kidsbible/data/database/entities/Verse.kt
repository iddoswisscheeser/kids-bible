package com.kidsbible.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index

@Entity(
    tableName = "verses",
    indices = [
        Index(value = ["book_number", "chapter", "verse"], unique = true),
        Index(value = ["text_en"]),
        Index(value = ["text_ko"])
    ]
)
data class Verse(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val book_number: Int,
    val book_name_en: String,
    val book_name_ko: String,
    val chapter: Int,
    val verse: Int,
    val text_en: String,
    val text_ko: String
)
