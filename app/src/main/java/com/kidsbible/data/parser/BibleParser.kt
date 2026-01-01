package com.kidsbible.data.parser

import android.content.Context
import com.kidsbible.data.database.entities.Book
import com.kidsbible.data.database.entities.Chapter
import com.kidsbible.data.database.entities.Verse
import com.kidsbible.util.Constants
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader

class BibleParser(private val context: Context) {
    
    suspend fun parseFiles(): ParseResult = withContext(Dispatchers.IO) {
        val englishVerses = parseFile("niv.btx")
        val koreanVerses = parseFile("knrv.btx")
        
        val verseMap = mutableMapOf<String, Pair<String, String>>()
        englishVerses.forEach { (key, text) -> 
            verseMap[key] = (text to (verseMap[key]?.second ?: ""))
        }
        koreanVerses.forEach { (key, text) -> 
            val existing = verseMap[key]
            verseMap[key] = ((existing?.first ?: "") to text)
        }
        
        val verses = mutableListOf<Verse>()
        val chapterMap = mutableMapOf<Pair<Int, Int>, Int>()
        
        verseMap.forEach { (key, texts) ->
            val parts = key.split(":")
            val bookNum = parts[0].toInt()
            val chapter = parts[1].toInt()
            val verse = parts[2].toInt()
            val bookInfo = Constants.BOOK_MAP[bookNum]!!
            
            verses.add(Verse(
                book_number = bookNum,
                book_name_en = bookInfo.nameEn,
                book_name_ko = bookInfo.nameKo,
                chapter = chapter,
                verse = verse,
                text_en = texts.first,
                text_ko = texts.second
            ))
            
            val chapterKey = bookNum to chapter
            chapterMap[chapterKey] = maxOf(chapterMap[chapterKey] ?: 0, verse)
        }
        
        val books = Constants.BOOK_MAP.map { (num, info) ->
            Book(
                book_number = num,
                name_en = info.nameEn,
                name_ko = info.nameKo,
                abbreviation_en = info.abbrevEn,
                abbreviation_ko = info.abbrevKo,
                chapter_count = info.chapterCount
            )
        }
        
        val chapters = chapterMap.map { (key, verseCount) ->
            Chapter(
                book_number = key.first,
                chapter_number = key.second,
                verse_count = verseCount
            )
        }
        
        ParseResult(verses, books, chapters)
    }
    
    private fun parseFile(filename: String): Map<String, String> {
        val verses = mutableMapOf<String, String>()
        val regex = Regex("""^(\d{2})[^\s]+\s+(\d+):(\d+)\s+(.+)$""")
        
        context.assets.open(filename).use { inputStream ->
            BufferedReader(InputStreamReader(inputStream, "UTF-8")).use { reader ->
                reader.readLine() // Skip first line (format version)
                reader.forEachLine { line ->
                    regex.matchEntire(line)?.let { match ->
                        val bookNum = match.groupValues[1].toInt()
                        val chapter = match.groupValues[2].toInt()
                        val verse = match.groupValues[3].toInt()
                        val text = match.groupValues[4]
                        verses["$bookNum:$chapter:$verse"] = text
                    }
                }
            }
        }
        return verses
    }
}

data class ParseResult(
    val verses: List<Verse>,
    val books: List<Book>,
    val chapters: List<Chapter>
)
