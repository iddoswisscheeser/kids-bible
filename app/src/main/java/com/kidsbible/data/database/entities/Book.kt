package com.kidsbible.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class Book(
    @PrimaryKey
    val book_number: Int,
    val name_en: String,
    val name_ko: String,
    val abbreviation_en: String,
    val abbreviation_ko: String,
    val chapter_count: Int
)
