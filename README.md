# Kids Bible

A clean, distraction-free Bible app designed specifically for children. No ads, no tracking, no internet required.

## What Makes This Different

**Truly Offline**  
Everything works without an internet connection. The entire Bible is stored locally on first launch. No data collection, no analytics, no cloud sync. Just you and the text.

**Dual Language**  
Every verse displays in both English (NIV) and Korean (KNRV) simultaneously. Perfect for bilingual families or language learning.

**Kid-Friendly Design**  
Simple navigation with large, readable text. Adjustable font sizes ensure comfort for young readers. The interface stays out of the way—no clutter, no distractions.

**Fast and Lightweight**  
Instant verse switching. No loading screens after initial setup. The app respects your device's battery and storage.

**Beautiful Backgrounds**  
Subtle, AI-generated artwork (created with ChatGPT) provides visual interest without overwhelming the text. Automatically adapts to light and dark modes.

## Features

- Single verse display with English and Korean text stacked vertically
- Three-tier navigation: Book, Chapter, Verse dropdowns
- Swipe gestures for quick verse-to-verse navigation
- Prev/Next buttons for sequential reading
- Two search modes:
  - Reference search: Jump directly to any verse (e.g., "John 3:16" or "요한복음 3:16")
  - Text search: Find keywords across both languages
- Font size controls (Small, Medium, Large)
- Remembers your last reading position
- Full support for system light/dark mode

## Technical Details

**Built With**
- Jetpack Compose for modern Android UI
- Room database for local storage
- Kotlin coroutines for smooth performance
- Material 3 design system

**Requirements**
- Android 8.0 (API 26) or higher
- ~10MB storage for the app and Bible text
- No internet connection needed after installation

**First Launch**
The app parses and indexes the Bible on first launch, which takes about 5-10 seconds. After that, everything is instant.

## Privacy

This app collects zero data. No permissions required beyond basic app functionality. No network access. Your reading history stays on your device.

## Development

Built following spec-driven development principles. See `SPEC.md` for complete technical specifications and `IMPLEMENTATION.md` for architecture details.

**Project Structure**
- MVVM architecture with Repository pattern
- Room database with optimized indexes
- Compose-based UI with Material 3 theming
- Full support for 66 books of the Bible

## License

This is a personal project. Bible translations used:
- NIV (New International Version) - English
- KNRV (Korean New Revised Version) - Korean

## Credits

Background artwork generated using ChatGPT's DALL-E integration.

---

**Version 1.0** - A simple tool for families who want their kids to engage with scripture without digital distractions.
