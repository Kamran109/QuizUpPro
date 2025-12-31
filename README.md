# QuizUp Pro - Simple Quiz Android App

## Overview
A simple and beautiful quiz application built with Kotlin and Jetpack Compose, featuring Material Design 3.

## Technical Specifications
- **compileSdk**: 36
- **targetSdk**: 36
- **minSdk**: 24
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Design System**: Material Design 3
- **Architecture**: MVVM (Model-View-ViewModel)

## Features Implemented

### 1. Category Selection Screen
- Displays 5 quiz categories in a beautiful 2-column grid
- **New**: Difficulty selector (Easy, Medium, Hard)
- **New**: Profile button to view stats
- Each category has:
  - Unique gradient background
  - Emoji icon
  - Category name

### 2. Quiz Screen
- Shows one question at a time with 4 multiple-choice options
- Features:
  - **New**: Timer countdown (30s Easy / 20s Medium / 10s Hard)
  - Progress indicator showing current question number
  - Live score display
  - Click to select answer
  - **Green color** for correct answers
  - **Red color** for wrong answers
  - **Auto-advances** to next question after 2 seconds
  - Beautiful card-based UI with animations

### 3. Result Screen
- Displays final score in format "X/10"
- Shows:
  - Score percentage
  - Performance-based message
  - Circular score display with gradient
  - "Back to Home" button

### 4. Profile Screen (New)
- **Stats Card**: Shows Total Quizzes Taken and Average Score
- **History List**: Shows detailed history of recent quizzes including:
  - Score
  - Date and Time
  - Difficulty level
  - Color-coded performance indicator

## Data Storage
- **Room Database**: Stores all quiz sessions locally
- **Entities**:
  - `QuizResultEntity`: Stores score, difficulty, category, and timestamp

## ⚠️ Firebase Setup (Required for Leaderboard)
This app uses Firebase Firestore for the leaderboard. You **MUST** add your own `google-services.json` file to the `app/` directory.

See [FIREBASE_SETUP.md](FIREBASE_SETUP.md) for detailed instructions.

## Data Structure

### Categories (5 total)
Each category contains 10 hardcoded questions.

### Questions
Each question has:
- Question text
- 4 answer options
- Correct answer index

## Project Structure

```
app/src/main/java/com/example/quizuppro/
├── MainActivity.kt                          # Main entry point
├── data/
│   └── QuizRepository.kt                   # Hardcoded quiz data (50 questions total)
├── model/
│   ├── Category.kt                         # Category data class
│   └── Question.kt                         # Question data class
├── navigation/
│   ├── Screen.kt                           # Navigation routes
│   └── QuizNavGraph.kt                     # Navigation graph
├── ui/
│   ├── screen/
│   │   ├── CategorySelectionScreen.kt     # Category grid screen
│   │   ├── QuizScreen.kt                  # Quiz gameplay screen
│   │   └── ResultScreen.kt                # Score display screen
│   └── theme/
│       ├── Color.kt                        # Material 3 colors
│       ├── Theme.kt                        # App theme
│       └── Type.kt                         # Typography
└── viewmodel/
    ├── CategoryViewModel.kt                # Category screen state
    └── QuizViewModel.kt                    # Quiz logic & state
```

## Key Dependencies
- Jetpack Compose BOM (2024.12.01)
- Material 3
- Navigation Compose (2.8.5)
- Lifecycle ViewModel Compose (2.8.7)
- Activity Compose (1.9.3)

## How It Works

1. **App Launch**: User sees the category selection screen with 5 colorful category cards
2. **Select Category**: User taps a category to start the quiz
3. **Answer Questions**: 
   - User sees one question at a time
   - Taps an option to answer
   - Correct answer turns green, wrong answer turns red
   - After 2 seconds, automatically moves to next question
4. **View Results**: After 10 questions, user sees their final score with performance feedback
5. **Return Home**: User can return to category selection to try another quiz

## Build Status
✅ **BUILD SUCCESSFUL** - The app compiles without errors and is ready to run!

## Next Steps (Not Implemented - As Per Requirements)
- Database integration (Room)
- Firebase integration
- User authentication
- Score persistence
- Leaderboard
- More categories
- Question randomization
- Timer per question

## How to Run
1. Open the project in Android Studio
2. Sync Gradle files
3. Connect an Android device or start an emulator (API 24+)
4. Click "Run" or use: `./gradlew installDebug`

## APK Location
After building, the APK can be found at:
`app/build/outputs/apk/debug/app-debug.apk`
