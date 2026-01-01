# Pre-Launch Checklist

## ✅ Completed Items

### Project Setup
- [x] Gradle configuration (root and app level)
- [x] Android manifest with proper permissions
- [x] Package structure following best practices
- [x] .gitignore for version control
- [x] ProGuard rules file

### Database Implementation
- [x] Room database setup
- [x] Verse entity with proper indexing
- [x] Book entity
- [x] Chapter entity
- [x] All DAOs with required queries
- [x] Database singleton pattern

### Data Layer
- [x] Bible parser for .btx files
- [x] Repository pattern implementation
- [x] Constants with all 66 books mapped
- [x] Reference parser for search
- [x] Navigation logic (next/prev with edge cases)

### UI Implementation
- [x] Material 3 theme with light/dark mode
- [x] MainActivity with Compose
- [x] MainViewModel with StateFlow
- [x] Main screen layout
- [x] Book/Chapter/Verse dropdowns
- [x] Search bar with Go button
- [x] Verse display (dual language, stacked)
- [x] Prev/Next buttons
- [x] Font size buttons (A-, A, A+)
- [x] Search results bottom sheet
- [x] Swipe gesture support

### Features
- [x] Single verse display
- [x] Dual language (English top, Korean bottom)
- [x] Reference search (English and Korean book names)
- [x] Text search (both languages)
- [x] Font size adjustment
- [x] Last position persistence
- [x] First launch database initialization
- [x] Loading indicator
- [x] Edge case handling (Genesis 1:1, Revelation 22:21)

### Documentation
- [x] SPEC.md - Complete technical specification
- [x] README.md - Project overview
- [x] IMPLEMENTATION.md - Implementation details
- [x] QUICKSTART.md - Setup and testing guide

## ⚠️ Before First Run

### Required Files
Verify these files exist in `app/src/main/assets/`:
- [ ] niv.btx (English Bible text)
- [ ] knrv.btx (Korean Bible text)

### Android Studio Setup
- [ ] Android Studio installed
- [ ] JDK 17+ configured
- [ ] Android SDK 26+ installed
- [ ] Gradle sync completed successfully

### Device/Emulator
- [ ] Android device connected OR emulator running
- [ ] Device running Android 8.0 (API 26) or higher
- [ ] USB debugging enabled (if physical device)

## 🔧 Optional Improvements

### Visual Polish
- [ ] Custom launcher icon (currently using default)
- [ ] Splash screen
- [ ] Custom color scheme
- [ ] App icon in multiple densities

### Testing
- [ ] Unit tests for ReferenceParser
- [ ] Unit tests for navigation logic
- [ ] UI tests for main flows
- [ ] Integration tests for database

### Performance
- [ ] Profile first launch time
- [ ] Optimize search query performance
- [ ] Test with large result sets
- [ ] Memory leak testing

### User Experience
- [ ] Add haptic feedback on swipe
- [ ] Smooth animations between verses
- [ ] Better error messages
- [ ] Tutorial/onboarding screen

### Accessibility
- [ ] Test with TalkBack
- [ ] Verify color contrast ratios
- [ ] Test with large system fonts
- [ ] Add content descriptions

## 📋 Testing Checklist

### Basic Functionality
- [ ] App launches without crash
- [ ] Database initializes on first launch
- [ ] Genesis 1:1 displays correctly
- [ ] Both English and Korean text visible

### Navigation
- [ ] Book dropdown shows all 66 books
- [ ] Chapter dropdown updates when book changes
- [ ] Verse dropdown shows correct count
- [ ] Prev button works
- [ ] Next button works
- [ ] Swipe left goes to previous verse
- [ ] Swipe right goes to next verse
- [ ] Can't go before Genesis 1:1
- [ ] Can't go after Revelation 22:21
- [ ] Auto-advance across chapters works
- [ ] Auto-advance across books works

### Search
- [ ] Reference search: "John 3:16" works
- [ ] Reference search: "요한복음 3:16" works
- [ ] Text search returns results
- [ ] Search results bottom sheet displays
- [ ] Tapping result navigates to verse
- [ ] Dismissing sheet works
- [ ] "No results found" shows for no matches

### Font Size
- [ ] A- decreases font size
- [ ] A resets to medium
- [ ] A+ increases font size
- [ ] Largest size fits longest verse
- [ ] Font size persists after restart

### Persistence
- [ ] Last verse position saved
- [ ] App reopens to last verse
- [ ] Font size preference saved

### UI/UX
- [ ] Light mode looks good
- [ ] Dark mode looks good
- [ ] Text is readable
- [ ] Buttons are tappable
- [ ] Dropdowns are usable
- [ ] No UI overlap or clipping

## 🚀 Ready to Launch When:
- [ ] All "Before First Run" items checked
- [ ] All "Basic Functionality" tests pass
- [ ] All "Navigation" tests pass
- [ ] All "Search" tests pass
- [ ] Bible asset files are in place
- [ ] No critical bugs found

## 📝 Known Limitations (Phase 1)
- No bookmarks/favorites
- No reading history
- No verse sharing
- No notes/highlights
- No cross-references
- Default launcher icon
- No onboarding tutorial
- Limited error messages

These are planned for Phase 2.
