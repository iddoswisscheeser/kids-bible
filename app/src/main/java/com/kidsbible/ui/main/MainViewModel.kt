package com.kidsbible.ui.main

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.kidsbible.data.database.entities.Book
import com.kidsbible.data.database.entities.Chapter
import com.kidsbible.data.database.entities.Verse
import com.kidsbible.data.repository.BibleRepository
import com.kidsbible.util.Constants
import com.kidsbible.util.ReferenceParser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BibleRepository(application)
    private val prefs = application.getSharedPreferences(Constants.PREF_NAME, Context.MODE_PRIVATE)
    
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()
    
    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books: StateFlow<List<Book>> = _books.asStateFlow()
    
    private val _chapters = MutableStateFlow<List<Chapter>>(emptyList())
    val chapters: StateFlow<List<Chapter>> = _chapters.asStateFlow()
    
    private val _searchResults = MutableStateFlow<List<Verse>>(emptyList())
    val searchResults: StateFlow<List<Verse>> = _searchResults.asStateFlow()
    
    private val _showSearchResults = MutableStateFlow(false)
    val showSearchResults: StateFlow<Boolean> = _showSearchResults.asStateFlow()
    
    private val _fontSize = MutableStateFlow(prefs.getString(Constants.PREF_FONT_SIZE, Constants.FONT_SIZE_MEDIUM)!!)
    val fontSize: StateFlow<String> = _fontSize.asStateFlow()
    
    init {
        viewModelScope.launch {
            if (!repository.isDatabaseInitialized()) {
                repository.initializeDatabase()
            }
            
            _books.value = repository.getAllBooks()
            
            val lastBook = prefs.getInt(Constants.PREF_LAST_BOOK, 1)
            val lastChapter = prefs.getInt(Constants.PREF_LAST_CHAPTER, 1)
            val lastVerse = prefs.getInt(Constants.PREF_LAST_VERSE, 1)
            
            loadVerse(lastBook, lastChapter, lastVerse)
        }
    }
    
    fun loadVerse(bookNumber: Int, chapter: Int, verse: Int) {
        viewModelScope.launch {
            val verseData = repository.getVerse(bookNumber, chapter, verse)
            if (verseData != null) {
                _chapters.value = repository.getChaptersForBook(bookNumber)
                _uiState.value = UiState.Success(verseData, bookNumber, chapter, verse)
                saveLastPosition(bookNumber, chapter, verse)
            }
        }
    }
    
    fun onBookSelected(bookNumber: Int) {
        viewModelScope.launch {
            _chapters.value = repository.getChaptersForBook(bookNumber)
            loadVerse(bookNumber, 1, 1)
        }
    }
    
    fun onChapterSelected(bookNumber: Int, chapter: Int) {
        loadVerse(bookNumber, chapter, 1)
    }
    
    fun onVerseSelected(bookNumber: Int, chapter: Int, verse: Int) {
        loadVerse(bookNumber, chapter, verse)
    }
    
    fun nextVerse() {
        val current = _uiState.value as? UiState.Success ?: return
        viewModelScope.launch {
            repository.getNextVerse(current.bookNumber, current.chapter, current.verseNumber)?.let { (b, c, v) ->
                loadVerse(b, c, v)
            }
        }
    }
    
    fun prevVerse() {
        val current = _uiState.value as? UiState.Success ?: return
        viewModelScope.launch {
            repository.getPrevVerse(current.bookNumber, current.chapter, current.verseNumber)?.let { (b, c, v) ->
                loadVerse(b, c, v)
            }
        }
    }
    
    fun search(query: String) {
        if (query.isBlank()) return
        
        val reference = ReferenceParser.parse(query)
        if (reference != null) {
            loadVerse(reference.bookNumber, reference.chapter, reference.verse)
        } else {
            viewModelScope.launch {
                _searchResults.value = repository.searchVerses(query)
                _showSearchResults.value = true
            }
        }
    }
    
    fun dismissSearchResults() {
        _showSearchResults.value = false
    }
    
    fun onSearchResultSelected(verse: Verse) {
        _showSearchResults.value = false
        loadVerse(verse.book_number, verse.chapter, verse.verse)
    }
    
    fun increaseFontSize() {
        _fontSize.value = when (_fontSize.value) {
            Constants.FONT_SIZE_SMALL -> Constants.FONT_SIZE_MEDIUM
            Constants.FONT_SIZE_MEDIUM -> Constants.FONT_SIZE_LARGE
            else -> Constants.FONT_SIZE_LARGE
        }
        saveFontSize()
    }
    
    fun decreaseFontSize() {
        _fontSize.value = when (_fontSize.value) {
            Constants.FONT_SIZE_LARGE -> Constants.FONT_SIZE_MEDIUM
            Constants.FONT_SIZE_MEDIUM -> Constants.FONT_SIZE_SMALL
            else -> Constants.FONT_SIZE_SMALL
        }
        saveFontSize()
    }
    
    fun resetFontSize() {
        _fontSize.value = Constants.FONT_SIZE_MEDIUM
        saveFontSize()
    }
    
    private fun saveLastPosition(bookNumber: Int, chapter: Int, verse: Int) {
        prefs.edit()
            .putInt(Constants.PREF_LAST_BOOK, bookNumber)
            .putInt(Constants.PREF_LAST_CHAPTER, chapter)
            .putInt(Constants.PREF_LAST_VERSE, verse)
            .apply()
    }
    
    private fun saveFontSize() {
        prefs.edit().putString(Constants.PREF_FONT_SIZE, _fontSize.value).apply()
    }
}

sealed class UiState {
    object Loading : UiState()
    data class Success(
        val verseData: Verse,
        val bookNumber: Int,
        val chapter: Int,
        val verseNumber: Int
    ) : UiState()
}
