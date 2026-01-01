package com.kidsbible.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.kidsbible.data.database.entities.Chapter

@Dao
interface ChapterDao {
    @Insert
    suspend fun insertAll(chapters: List<Chapter>)
    
    @Query("SELECT * FROM chapters WHERE book_number = :bookNumber ORDER BY chapter_number")
    suspend fun getChaptersForBook(bookNumber: Int): List<Chapter>
    
    @Query("SELECT * FROM chapters WHERE book_number = :bookNumber AND chapter_number = :chapterNumber LIMIT 1")
    suspend fun getChapter(bookNumber: Int, chapterNumber: Int): Chapter?
}
