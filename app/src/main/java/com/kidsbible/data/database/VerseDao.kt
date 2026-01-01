package com.kidsbible.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.kidsbible.data.database.entities.Verse

@Dao
interface VerseDao {
    @Insert
    suspend fun insertAll(verses: List<Verse>)
    
    @Query("SELECT * FROM verses WHERE book_number = :bookNumber AND chapter = :chapter AND verse = :verse LIMIT 1")
    suspend fun getVerse(bookNumber: Int, chapter: Int, verse: Int): Verse?
    
    @Query("SELECT * FROM verses WHERE text_en LIKE '%' || :query || '%' OR text_ko LIKE '%' || :query || '%' COLLATE NOCASE LIMIT 100")
    suspend fun searchVerses(query: String): List<Verse>
    
    @Query("SELECT COUNT(*) FROM verses")
    suspend fun getCount(): Int
}
