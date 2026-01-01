# Kids Bible App - Technical Specification

## 1. Overview
A simple, offline, ad-free dual-language (English/Korean) Bible app for kids with basic search and navigation capabilities.

## 2. Technical Stack
- **Framework**: Jetpack Compose
- **Language**: Kotlin
- **Min SDK**: 26 (Android 8.0)
- **Target SDK**: Latest stable
- **Database**: Room (SQLite)
- **Persistence**: SharedPreferences for user settings
- **Architecture**: MVVM with Repository pattern

## 3. Data Structure

### 3.1 Source Files
- Location: `assets/niv.btx` (English), `assets/knrv.btx` (Korean)
- Format: `{2-digit-book-code}{book-abbreviation} {chapter}:{verse} {text}`
- Example: `01Gn 1:1 In the beginning God created...`
- First line: Format version marker (`01`)
- Total: 66 books (Old + New Testament)

### 3.2 Database Schema

#### Table: `verses`
```sql
CREATE TABLE verses (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    book_number INTEGER NOT NULL,
    book_name_en TEXT NOT NULL,
    book_name_ko TEXT NOT NULL,
    chapter INTEGER NOT NULL,
    verse INTEGER NOT NULL,
    text_en TEXT NOT NULL,
    text_ko TEXT NOT NULL,
    UNIQUE(book_number, chapter, verse)
)
CREATE INDEX idx_book_chapter_verse ON verses(book_number, chapter, verse)
CREATE INDEX idx_search_en ON verses(text_en)
CREATE INDEX idx_search_ko ON verses(text_ko)
```

#### Table: `books`
```sql
CREATE TABLE books (
    book_number INTEGER PRIMARY KEY,
    name_en TEXT NOT NULL,
    name_ko TEXT NOT NULL,
    abbreviation_en TEXT NOT NULL,
    abbreviation_ko TEXT NOT NULL,
    chapter_count INTEGER NOT NULL
)
```

#### Table: `chapters`
```sql
CREATE TABLE chapters (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    book_number INTEGER NOT NULL,
    chapter_number INTEGER NOT NULL,
    verse_count INTEGER NOT NULL,
    UNIQUE(book_number, chapter_number),
    FOREIGN KEY(book_number) REFERENCES books(book_number)
)
```

### 3.3 SharedPreferences Keys
- `last_book_number`: INT (default: 1 - Genesis)
- `last_chapter`: INT (default: 1)
- `last_verse`: INT (default: 1)
- `font_size`: STRING ("small", "medium", "large", default: "medium")

## 4. Features

### 4.1 Main Screen Layout

```
┌─────────────────────────────────────┐
│ [Search field...        ] [Go]      │
│ [Book ▼] [Chapter ▼] [Verse ▼]     │
│                                     │
│ ┌─────────────────────────────────┐ │
│ │                                 │ │
│ │   English Verse Text            │ │
│ │   (Top half)                    │ │
│ │                                 │ │
│ ├─────────────────────────────────┤ │
│ │                                 │ │
│ │   Korean Verse Text             │ │
│ │   (Bottom half)                 │ │
│ │                                 │ │
│ └─────────────────────────────────┘ │
│                                     │
│      [< Prev]  [Next >]             │
│                                     │
│      [A-] [A] [A+]                  │
└─────────────────────────────────────┘
```

### 4.2 Navigation

#### Dropdowns
- **Book Dropdown**: Lists all 66 books (full names in English)
- **Chapter Dropdown**: Lists chapters 1-N for selected book
- **Verse Dropdown**: Lists verses 1-N for selected chapter
- Selecting any dropdown updates the display immediately

#### Prev/Next Buttons
- Navigate verse-by-verse
- Auto-advance across chapter boundaries
- Auto-advance across book boundaries
- Edge cases:
  - Prev button disabled at Genesis 1:1
  - Next button disabled at Revelation 22:21

#### Swipe Gestures
- Swipe left: Previous verse (same behavior as Prev button)
- Swipe right: Next verse (same behavior as Next button)

### 4.3 Search Functionality

#### Single Search Field
- Located at top of screen
- "Go" button to execute search
- Two search modes (auto-detected):

#### Mode 1: Reference Search
- **Format**: `{BookName} {Chapter}:{Verse}`
- **Examples**: 
  - "Matthew 1:1"
  - "마태복음 1:1"
  - "Genesis 3:16"
  - "창세기 3:16"
- **Behavior**: 
  - Parse input
  - Navigate directly to specified verse
  - Show error toast if reference not found
- **Supported book names**: Full English and Korean names only (no abbreviations)

#### Mode 2: Text Search
- **Trigger**: Any input that doesn't match reference format
- **Behavior**:
  - Search both English and Korean text (case-insensitive)
  - Show results in bottom sheet
- **Bottom Sheet Display**:
  - List of matching verses
  - Each result shows: `{Book} {Chapter}:{Verse}` + text snippet (first 100 chars)
  - Highlight matching text in snippet
  - Tap result → dismiss sheet and navigate to verse
  - Show "No results found" if no matches

### 4.4 Font Size Adjustment
- Three buttons: `[A-]` `[A]` `[A+]`
- Three sizes: Small, Medium (default), Large
- **Constraint**: Large size must fit longest verse (both languages stacked) without scrolling
  - Longest English: ~450 characters (Ezekiel 48:21)
  - Longest Korean: ~210 characters (2 Samuel 14:32)
- Font size persisted in SharedPreferences
- Applies to both English and Korean text

### 4.5 Verse Display
- **Layout**: Vertical stack (English top, Korean bottom)
- **Verse numbers**: Small, muted color, inline at start of text
- **Line spacing**: 1.5x for readability
- **Separation**: Subtle divider line or extra spacing between languages
- **Padding**: Generous margins around text

### 4.6 First Launch
- Parse both .btx files
- Populate Room database (verses, books, chapters tables)
- Show loading indicator during parsing
- After completion, navigate to Genesis 1:1

### 4.7 Subsequent Launches
- Load last read position from SharedPreferences
- Navigate to last book/chapter/verse
- If no saved position, default to Genesis 1:1

## 5. Design Specifications

### 5.1 Theme
- Material 3 design system
- Support system light/dark mode
- Dynamic color scheme (adapts automatically)

### 5.2 Colors
- **Background**: Surface color (white in light, dark gray in dark mode)
- **Text**: OnSurface color (high contrast, auto-adapts)
- **Accent**: Single subtle color for interactive elements (soft blue/green)
- **Verse numbers**: OnSurface with 60% opacity
- **Divider**: OnSurface with 12% opacity
- **Search highlight**: Yellow tint (light mode), darker yellow (dark mode)

### 5.3 Typography
- **Font family**: System default (Roboto) or rounded sans-serif
- **Verse text sizes**:
  - Small: 14sp
  - Medium: 18sp
  - Large: 22sp (calibrated to fit longest verses)
- **Verse numbers**: 0.7x of verse text size
- **Dropdowns/buttons**: 16sp
- **Line height**: 1.5x font size

### 5.4 Spacing
- **Screen padding**: 16dp
- **Between dropdowns**: 8dp
- **Between sections**: 24dp
- **Touch targets**: Minimum 48dp

### 5.5 Accessibility
- High contrast text
- Large touch targets
- Support system font scaling (up to a point)
- Content descriptions for screen readers

## 6. Error Handling

### 6.1 Database Errors
- If parsing fails on first launch, show error dialog with retry option
- Log errors for debugging

### 6.2 Search Errors
- Invalid reference format: Show toast "Verse not found"
- Empty search: Show toast "Please enter search text"
- No results: Show "No results found" in bottom sheet

### 6.3 Navigation Errors
- Attempting to go before Genesis 1:1: Disable/ignore
- Attempting to go after Revelation 22:21: Disable/ignore

## 7. Performance Requirements
- First launch parsing: Complete within 10 seconds on mid-range device
- Search results: Return within 500ms for typical queries
- Navigation: Instant (<100ms) verse switching
- Smooth swipe gestures (60fps)

## 8. Testing Requirements
- Unit tests for:
  - Reference parser
  - Navigation logic (especially edge cases)
  - Search functionality
- UI tests for:
  - Dropdown interactions
  - Swipe gestures
  - Search flow

## 9. Future Enhancements (Phase 2)
- Bookmarks/favorites
- Reading history
- Verse sharing
- Notes/highlights
- Reading plans
- Cross-references

## 10. Book List Reference

### Old Testament (39 books)
01. Genesis (창세기)
02. Exodus (출애굽기)
03. Leviticus (레위기)
04. Numbers (민수기)
05. Deuteronomy (신명기)
06. Joshua (여호수아)
07. Judges (사사기)
08. Ruth (룻기)
09. 1 Samuel (사무엘상)
10. 2 Samuel (사무엘하)
11. 1 Kings (열왕기상)
12. 2 Kings (열왕기하)
13. 1 Chronicles (역대상)
14. 2 Chronicles (역대하)
15. Ezra (에스라)
16. Nehemiah (느헤미야)
17. Esther (에스더)
18. Job (욥기)
19. Psalms (시편)
20. Proverbs (잠언)
21. Ecclesiastes (전도서)
22. Song of Solomon (아가)
23. Isaiah (이사야)
24. Jeremiah (예레미야)
25. Lamentations (예레미야애가)
26. Ezekiel (에스겔)
27. Daniel (다니엘)
28. Hosea (호세아)
29. Joel (요엘)
30. Amos (아모스)
31. Obadiah (오바댜)
32. Jonah (요나)
33. Micah (미가)
34. Nahum (나훔)
35. Habakkuk (하박국)
36. Zephaniah (스바냐)
37. Haggai (학개)
38. Zechariah (스가랴)
39. Malachi (말라기)

### New Testament (27 books)
40. Matthew (마태복음)
41. Mark (마가복음)
42. Luke (누가복음)
43. John (요한복음)
44. Acts (사도행전)
45. Romans (로마서)
46. 1 Corinthians (고린도전서)
47. 2 Corinthians (고린도후서)
48. Galatians (갈라디아서)
49. Ephesians (에베소서)
50. Philippians (빌립보서)
51. Colossians (골로새서)
52. 1 Thessalonians (데살로니가전서)
53. 2 Thessalonians (데살로니가후서)
54. 1 Timothy (디모데전서)
55. 2 Timothy (디모데후서)
56. Titus (디도서)
57. Philemon (빌레몬서)
58. Hebrews (히브리서)
59. James (야고보서)
60. 1 Peter (베드로전서)
61. 2 Peter (베드로후서)
62. 1 John (요한일서)
63. 2 John (요한이서)
64. 3 John (요한삼서)
65. Jude (유다서)
66. Revelation (요한계시록)

## 11. Implementation Notes

### 11.1 Parsing Logic
- Skip first line (format version marker)
- Regex pattern: `^(\d{2})([^\s]+)\s+(\d+):(\d+)\s+(.+)$`
- Extract: book_code, book_abbrev, chapter, verse, text
- Map book codes to full names (hardcoded lookup table)

### 11.2 Reference Search Parser
- Regex pattern: `^(.+?)\s+(\d+):(\d+)$`
- Extract: book_name, chapter, verse
- Normalize book name (trim, lowercase for comparison)
- Match against both English and Korean book names

### 11.3 Text Search
- Use Room FTS (Full-Text Search) or LIKE query
- Query: `SELECT * FROM verses WHERE text_en LIKE '%query%' OR text_ko LIKE '%query%' COLLATE NOCASE`
- Limit results to 100 for performance

### 11.4 Navigation Logic
```kotlin
fun getNextVerse(currentBook: Int, currentChapter: Int, currentVerse: Int): Triple<Int, Int, Int>? {
    // Try next verse in current chapter
    if (verseExists(currentBook, currentChapter, currentVerse + 1)) {
        return Triple(currentBook, currentChapter, currentVerse + 1)
    }
    // Try first verse of next chapter
    if (chapterExists(currentBook, currentChapter + 1)) {
        return Triple(currentBook, currentChapter + 1, 1)
    }
    // Try first verse of next book
    if (bookExists(currentBook + 1)) {
        return Triple(currentBook + 1, 1, 1)
    }
    // End of Bible
    return null
}
```

## 12. File Structure
```
kids-bible/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── assets/
│   │   │   │   ├── niv.btx
│   │   │   │   └── knrv.btx
│   │   │   ├── java/com/kidsbible/
│   │   │   │   ├── data/
│   │   │   │   │   ├── database/
│   │   │   │   │   │   ├── BibleDatabase.kt
│   │   │   │   │   │   ├── VerseDao.kt
│   │   │   │   │   │   ├── BookDao.kt
│   │   │   │   │   │   └── entities/
│   │   │   │   │   ├── repository/
│   │   │   │   │   │   └── BibleRepository.kt
│   │   │   │   │   └── parser/
│   │   │   │   │       └── BibleParser.kt
│   │   │   │   ├── ui/
│   │   │   │   │   ├── main/
│   │   │   │   │   │   ├── MainActivity.kt
│   │   │   │   │   │   ├── MainScreen.kt
│   │   │   │   │   │   └── MainViewModel.kt
│   │   │   │   │   ├── components/
│   │   │   │   │   │   ├── VerseDisplay.kt
│   │   │   │   │   │   ├── NavigationBar.kt
│   │   │   │   │   │   ├── SearchBar.kt
│   │   │   │   │   │   └── SearchResultsSheet.kt
│   │   │   │   │   └── theme/
│   │   │   │   │       └── Theme.kt
│   │   │   │   └── util/
│   │   │   │       ├── ReferenceParser.kt
│   │   │   │       └── Constants.kt
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   └── build.gradle.kts
├── SPEC.md
└── README.md
```

---

**Document Version**: 1.0  
**Last Updated**: 2026-01-01  
**Status**: Ready for Implementation
