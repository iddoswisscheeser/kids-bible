package com.kidsbible.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.kidsbible.data.database.entities.Book
import com.kidsbible.data.database.entities.Chapter
import com.kidsbible.data.database.entities.Verse

@Database(
    entities = [Verse::class, Book::class, Chapter::class],
    version = 1,
    exportSchema = false
)
abstract class BibleDatabase : RoomDatabase() {
    abstract fun verseDao(): VerseDao
    abstract fun bookDao(): BookDao
    abstract fun chapterDao(): ChapterDao
    
    companion object {
        @Volatile
        private var INSTANCE: BibleDatabase? = null
        
        fun getDatabase(context: Context): BibleDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BibleDatabase::class.java,
                    "bible_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
