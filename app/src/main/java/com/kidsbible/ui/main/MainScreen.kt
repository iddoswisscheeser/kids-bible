package com.kidsbible.ui.main

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kidsbible.R
import com.kidsbible.data.database.entities.Book
import com.kidsbible.data.database.entities.Chapter
import com.kidsbible.data.database.entities.Verse
import com.kidsbible.ui.components.SearchBar
import com.kidsbible.ui.components.SearchResultsSheet
import com.kidsbible.ui.components.VerseDisplay
import com.kidsbible.util.Constants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: MainViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val books by viewModel.books.collectAsState()
    val chapters by viewModel.chapters.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()
    val showSearchResults by viewModel.showSearchResults.collectAsState()
    val fontSize by viewModel.fontSize.collectAsState()
    
    var searchQuery by remember { mutableStateOf("") }
    
    val isDarkTheme = isSystemInDarkTheme()
    val backgroundRes = if (isDarkTheme) R.drawable.background_dark else R.drawable.background_light
    
    Scaffold { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .paint(
                    painter = painterResource(id = backgroundRes),
                    contentScale = ContentScale.FillBounds,
                    alpha = 0.3f
                )
        ) {
            when (val state = uiState) {
                is UiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is UiState.Success -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        SearchBar(
                            query = searchQuery,
                            onQueryChange = { searchQuery = it },
                            onSearch = { viewModel.search(searchQuery) }
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        NavigationDropdowns(
                            books = books,
                            chapters = chapters,
                            currentBook = state.bookNumber,
                            currentChapter = state.chapter,
                            currentVerse = state.verseNumber,
                            onBookSelected = { viewModel.onBookSelected(it) },
                            onChapterSelected = { viewModel.onChapterSelected(state.bookNumber, it) },
                            onVerseSelected = { viewModel.onVerseSelected(state.bookNumber, state.chapter, it) }
                        )
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        var swipeOffset by remember { mutableStateOf(0f) }
                        
                        VerseDisplay(
                            verse = state.verseData,
                            fontSize = fontSize,
                            modifier = Modifier
                                .weight(1f)
                                .pointerInput(state.bookNumber, state.chapter, state.verseNumber) {
                                    detectHorizontalDragGestures(
                                        onDragEnd = {
                                            if (swipeOffset > 100) {
                                                viewModel.prevVerse()
                                            } else if (swipeOffset < -100) {
                                                viewModel.nextVerse()
                                            }
                                            swipeOffset = 0f
                                        },
                                        onHorizontalDrag = { _, dragAmount ->
                                            swipeOffset += dragAmount
                                        }
                                    )
                                }
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        NavigationButtons(
                            onPrev = { viewModel.prevVerse() },
                            onNext = { viewModel.nextVerse() },
                            canGoPrev = state.bookNumber > 1 || state.chapter > 1 || state.verseNumber > 1,
                            canGoNext = state.bookNumber < 66 || state.chapter < chapters.lastOrNull()?.chapter_number ?: 1 || state.verseNumber < chapters.find { it.chapter_number == state.chapter }?.verse_count ?: 1
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        FontSizeButtons(
                            onDecrease = { viewModel.decreaseFontSize() },
                            onReset = { viewModel.resetFontSize() },
                            onIncrease = { viewModel.increaseFontSize() }
                        )
                    }
                }
            }
            
            if (showSearchResults) {
                SearchResultsSheet(
                    results = searchResults,
                    onDismiss = { viewModel.dismissSearchResults() },
                    onResultSelected = { viewModel.onSearchResultSelected(it) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationDropdowns(
    books: List<Book>,
    chapters: List<Chapter>,
    currentBook: Int,
    currentChapter: Int,
    currentVerse: Int,
    onBookSelected: (Int) -> Unit,
    onChapterSelected: (Int) -> Unit,
    onVerseSelected: (Int) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        var bookExpanded by remember { mutableStateOf(false) }
        var chapterExpanded by remember { mutableStateOf(false) }
        var verseExpanded by remember { mutableStateOf(false) }
        
        val currentBookData = books.find { it.book_number == currentBook }
        val currentChapterData = chapters.find { it.chapter_number == currentChapter }
        
        ExposedDropdownMenuBox(
            expanded = bookExpanded,
            onExpandedChange = { bookExpanded = it },
            modifier = Modifier.weight(1f)
        ) {
            OutlinedTextField(
                value = currentBookData?.name_en ?: "",
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = bookExpanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = bookExpanded,
                onDismissRequest = { bookExpanded = false }
            ) {
                books.forEach { book ->
                    DropdownMenuItem(
                        text = { Text(book.name_en) },
                        onClick = {
                            onBookSelected(book.book_number)
                            bookExpanded = false
                        }
                    )
                }
            }
        }
        
        ExposedDropdownMenuBox(
            expanded = chapterExpanded,
            onExpandedChange = { chapterExpanded = it },
            modifier = Modifier.weight(0.5f)
        ) {
            OutlinedTextField(
                value = currentChapter.toString(),
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = chapterExpanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = chapterExpanded,
                onDismissRequest = { chapterExpanded = false }
            ) {
                chapters.forEach { chapter ->
                    DropdownMenuItem(
                        text = { Text(chapter.chapter_number.toString()) },
                        onClick = {
                            onChapterSelected(chapter.chapter_number)
                            chapterExpanded = false
                        }
                    )
                }
            }
        }
        
        ExposedDropdownMenuBox(
            expanded = verseExpanded,
            onExpandedChange = { verseExpanded = it },
            modifier = Modifier.weight(0.5f)
        ) {
            OutlinedTextField(
                value = currentVerse.toString(),
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = verseExpanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = verseExpanded,
                onDismissRequest = { verseExpanded = false }
            ) {
                val verseCount = currentChapterData?.verse_count ?: 1
                (1..verseCount).forEach { verse ->
                    DropdownMenuItem(
                        text = { Text(verse.toString()) },
                        onClick = {
                            onVerseSelected(verse)
                            verseExpanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun NavigationButtons(
    onPrev: () -> Unit,
    onNext: () -> Unit,
    canGoPrev: Boolean,
    canGoNext: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = onPrev,
            enabled = canGoPrev,
            modifier = Modifier.padding(horizontal = 8.dp)
        ) {
            Text("< Prev")
        }
        Button(
            onClick = onNext,
            enabled = canGoNext,
            modifier = Modifier.padding(horizontal = 8.dp)
        ) {
            Text("Next >")
        }
    }
}

@Composable
fun FontSizeButtons(
    onDecrease: () -> Unit,
    onReset: () -> Unit,
    onIncrease: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = onDecrease,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            Text("A-", fontSize = 14.sp)
        }
        Button(
            onClick = onReset,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            Text("A", fontSize = 16.sp)
        }
        Button(
            onClick = onIncrease,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            Text("A+", fontSize = 18.sp)
        }
    }
}
