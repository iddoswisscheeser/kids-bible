package com.kidsbible.util

object ReferenceParser {
    private val regex = Regex("""^(.+?)\s+(\d+):(\d+)$""")
    
    fun parse(input: String): Reference? {
        val match = regex.matchEntire(input.trim()) ?: return null
        val bookName = match.groupValues[1].trim()
        val chapter = match.groupValues[2].toIntOrNull() ?: return null
        val verse = match.groupValues[3].toIntOrNull() ?: return null
        
        val bookNumber = findBookNumber(bookName) ?: return null
        return Reference(bookNumber, chapter, verse)
    }
    
    private fun findBookNumber(name: String): Int? {
        val normalized = name.lowercase().trim()
        return Constants.BOOK_MAP.entries.find { (_, info) ->
            info.nameEn.lowercase() == normalized || info.nameKo == name.trim()
        }?.key
    }
}

data class Reference(
    val bookNumber: Int,
    val chapter: Int,
    val verse: Int
)
