package com.kidsbible.data.repository

import android.content.Context
import com.kidsbible.data.database.BibleDatabase
import com.kidsbible.data.database.entities.Book
import com.kidsbible.data.database.entities.Chapter
import com.kidsbible.data.database.entities.Verse
import com.kidsbible.data.parser.BibleParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class BibleRepository(context: Context) {
    private val database = BibleDatabase.getDatabase(context)
    private val verseDao = database.verseDao()
    private val bookDao = database.bookDao()
    private val chapterDao = database.chapterDao()
    private val parser = BibleParser(context)
    
    suspend fun isDatabaseInitialized(): Boolean = withContext(Dispatchers.IO) {
        verseDao.getCount() > 0
    }
    
    suspend fun initializeDatabase() = withContext(Dispatchers.IO) {
        val result = parser.parseFiles()
        bookDao.insertAll(result.books)
        chapterDao.insertAll(result.chapters)
        verseDao.insertAll(result.verses)
    }
    
    suspend fun getVerse(bookNumber: Int, chapter: Int, verse: Int): Verse? =
        withContext(Dispatchers.IO) {
            verseDao.getVerse(bookNumber, chapter, verse)
        }
    
    suspend fun getAllBooks(): List<Book> = withContext(Dispatchers.IO) {
        bookDao.getAllBooks()
    }
    
    suspend fun getBook(bookNumber: Int): Book? = withContext(Dispatchers.IO) {
        bookDao.getBook(bookNumber)
    }
    
    suspend fun getBookByName(name: String): Book? = withContext(Dispatchers.IO) {
        bookDao.getBookByName(name)
    }
    
    suspend fun getChaptersForBook(bookNumber: Int): List<Chapter> =
        withContext(Dispatchers.IO) {
            chapterDao.getChaptersForBook(bookNumber)
        }
    
    suspend fun getChapter(bookNumber: Int, chapterNumber: Int): Chapter? =
        withContext(Dispatchers.IO) {
            chapterDao.getChapter(bookNumber, chapterNumber)
        }
    
    suspend fun searchVerses(query: String): List<Verse> = withContext(Dispatchers.IO) {
        verseDao.searchVerses(query)
    }
    
    suspend fun getNextVerse(bookNumber: Int, chapter: Int, verse: Int): Triple<Int, Int, Int>? =
        withContext(Dispatchers.IO) {
            val currentChapter = chapterDao.getChapter(bookNumber, chapter)
            if (currentChapter != null && verse < currentChapter.verse_count) {
                return@withContext Triple(bookNumber, chapter, verse + 1)
            }
            
            val book = bookDao.getBook(bookNumber)
            if (book != null && chapter < book.chapter_count) {
                return@withContext Triple(bookNumber, chapter + 1, 1)
            }
            
            if (bookNumber < 66) {
                return@withContext Triple(bookNumber + 1, 1, 1)
            }
            
            null
        }
    
    suspend fun getPrevVerse(bookNumber: Int, chapter: Int, verse: Int): Triple<Int, Int, Int>? =
        withContext(Dispatchers.IO) {
            if (verse > 1) {
                return@withContext Triple(bookNumber, chapter, verse - 1)
            }
            
            if (chapter > 1) {
                val prevChapter = chapterDao.getChapter(bookNumber, chapter - 1)
                return@withContext prevChapter?.let { Triple(bookNumber, chapter - 1, it.verse_count) }
            }
            
            if (bookNumber > 1) {
                val prevBook = bookDao.getBook(bookNumber - 1)
                if (prevBook != null) {
                    val lastChapter = chapterDao.getChapter(bookNumber - 1, prevBook.chapter_count)
                    return@withContext lastChapter?.let { Triple(bookNumber - 1, prevBook.chapter_count, it.verse_count) }
                }
            }
            
            null
        }
}
