# Firebase Setup Required ⚠️

To make the Leaderboard feature work, you must connect this app to Firebase.

### Steps:
1. Go to [Firebase Console](https://console.firebase.google.com/).
2. Create a new project.
3. Add an Android app with package name: `com.example.quizuppro`
4. Download the `google-services.json` file.
5. Place the `google-services.json` file in the `app/` folder of this project (next to `build.gradle.kts`).
6. Enable **Cloud Firestore** in the Firebase Console:
   - Go to Build -> Firestore Database.
   - Click "Create Database".
   - Start in **Test Mode** (for development).
7. Rebuild and Run the app.

> **Note**: If you try to run the app without `google-services.json`, the build will fail with an error: `File google-services.json is missing`.
