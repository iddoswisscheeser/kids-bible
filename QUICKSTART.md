# Quick Start Guide

## Prerequisites
- Android Studio (latest version recommended)
- JDK 17 or higher
- Android device or emulator (API 26+)

## Setup Steps

### 1. Open Project
```bash
# Navigate to project directory
cd /mnt/c/Users/matth/Documents/Code/kids-bible

# Open in Android Studio
# File → Open → Select this directory
```

### 2. Sync Gradle
- Android Studio will automatically prompt to sync Gradle
- Click "Sync Now" if prompted
- Wait for dependencies to download

### 3. Verify Assets
Ensure bible files are in place:
- `app/src/main/assets/niv.btx` (English)
- `app/src/main/assets/knrv.btx` (Korean)

### 4. Run the App
- Connect Android device (USB debugging enabled) OR start emulator
- Click green "Run" button (▶) in Android Studio
- Select target device
- Wait for build and installation

## First Launch
- App will show loading indicator
- Database initialization takes ~5-10 seconds
- Once complete, Genesis 1:1 will display

## Testing the Features

### Navigation
1. **Dropdowns**: Tap any dropdown to select book/chapter/verse
2. **Buttons**: Use "< Prev" and "Next >" buttons
3. **Swipe**: Swipe left (prev) or right (next)

### Search
1. **Reference Search**: 
   - Type "John 3:16" or "요한복음 3:16"
   - Click "Go"
   - Verse displays immediately

2. **Text Search**:
   - Type any keyword (e.g., "love", "사랑")
   - Click "Go"
   - Bottom sheet shows results
   - Tap any result to navigate

### Font Size
- Click "A-" to decrease
- Click "A" to reset to medium
- Click "A+" to increase

### Persistence
- Close and reopen app
- Should return to last verse you were reading

## Troubleshooting

### Build Errors
- **Gradle sync failed**: Check internet connection, retry sync
- **SDK not found**: Install required SDK versions via SDK Manager
- **Kotlin version mismatch**: Update Kotlin plugin in Android Studio

### Runtime Errors
- **App crashes on launch**: Check Logcat for errors
- **Database not initializing**: Verify .btx files are in assets folder
- **Search not working**: Check database was initialized successfully

### Common Issues
1. **Assets not found**: 
   - Ensure .btx files are in `app/src/main/assets/`
   - Clean and rebuild project

2. **Slow first launch**:
   - Normal - parsing 66 books takes time
   - Subsequent launches are instant

3. **Dropdowns not showing data**:
   - Wait for database initialization to complete
   - Check Logcat for parsing errors

## Development Tips

### Viewing Database
Use Android Studio's Database Inspector:
- View → Tool Windows → App Inspection
- Select "Database Inspector" tab
- Explore verses, books, chapters tables

### Debugging
- Set breakpoints in MainViewModel
- Use Logcat to view logs
- Check SharedPreferences in Device File Explorer

### Making Changes
- UI changes: Edit composables in `ui/` package
- Data logic: Edit repository or DAOs
- Business logic: Edit MainViewModel
- After changes: Rebuild and run

## Next Steps
- Customize theme colors in `Theme.kt`
- Add custom launcher icon
- Implement Phase 2 features (bookmarks, etc.)
- Add unit tests
- Optimize performance

## Support
Refer to:
- `SPEC.md` for detailed specifications
- `IMPLEMENTATION.md` for architecture details
- `README.md` for project overview
