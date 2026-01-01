package com.kidsbible.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.kidsbible.data.database.entities.Book

@Dao
interface BookDao {
    @Insert
    suspend fun insertAll(books: List<Book>)
    
    @Query("SELECT * FROM books ORDER BY book_number")
    suspend fun getAllBooks(): List<Book>
    
    @Query("SELECT * FROM books WHERE book_number = :bookNumber LIMIT 1")
    suspend fun getBook(bookNumber: Int): Book?
    
    @Query("SELECT * FROM books WHERE LOWER(name_en) = LOWER(:name) OR LOWER(name_ko) = LOWER(:name) LIMIT 1")
    suspend fun getBookByName(name: String): Book?
}
