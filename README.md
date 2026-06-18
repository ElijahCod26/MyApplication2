# My Application - User Authentication System

A modern Android application demonstrating a complete user onboarding flow with local data persistence using Kotlin and SQLite.

## ✨ Features
- **User Registration**: Create accounts with name, email, and password.
- **Secure Login**: Authentication against a local SQLite database.
- **Dashboard**: Personalized user greeting and account overview.
- **Database Viewer**: A hidden administrative view to inspect stored records.
- **Material 3 Design**: Utilizing the latest Android design standards.

## 🛠 Tech Stack
- **Language**: Kotlin
- **UI Architecture**: XML (ConstraintLayout, ScrollView, MaterialCardView)
- **Database**: SQLite (SQLiteOpenHelper)
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 37 (Android 15)

## 📁 Project Structure
- `DatabaseHelper.kt`: Manages SQLite schema and CRUD operations.
- `RegisterActivity.kt`: Handles user sign-up logic.
- `LoginActivity.kt`: Handles user authentication.
- `MainActivity.kt`: Dashboard landing page.
- `UserListActivity.kt`: Displays stored database records.
- `Extensions.kt`: Kotlin utility functions for cleaner code.

## 🚀 How to Run
1. Clone the repository.
2. Open in Android Studio (Ladybug or newer).
3. Sync Gradle and run on an emulator or physical device (API 24+).
