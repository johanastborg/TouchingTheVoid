# Schrödinger's Cat: Dark Matter Search

A 2D Android game where you play as Schrödinger's Cat searching for dark matter in a mesh-like world.

## Project Structure

- **app/**: Contains the Android application code.
  - `src/main/java/com/example/schrodingerscat/`: Kotlin source code.
    - `GameView.kt`: Custom SurfaceView handling the game loop and rendering.
    - `MainActivity.kt`: Entry point activity.
  - `build.gradle.kts`: App-level build configuration.
- **functions/**: specific code for the Firebase Cloud Functions backend.
  - `index.js`: Backend logic (Node.js).

## Setup Instructions

### 1. Firebase Setup

To connect this app to a real Firebase project:

1.  Go to the [Firebase Console](https://console.firebase.google.com/).
2.  Create a new project.
3.  Add an Android app to the project using the package name `com.example.schrodingerscat`.
4.  Download the `google-services.json` file.
5.  Place `google-services.json` in the `app/` directory (next to `build.gradle.kts`).

### 2. Backend Deployment

To deploy the backend functions:

1.  Install Firebase CLI: `npm install -g firebase-tools`
2.  Login: `firebase login`
3.  Initialize Firebase in the project root if needed (or just in `functions/`): `firebase init`
4.  Deploy: `firebase deploy --only functions`

### 3. Running the Game

1.  Open the project in Android Studio.
2.  Sync Gradle files.
3.  Connect an Android device or start an emulator.
4.  Run the `app` configuration.

## Game Mechanics

- **Controls**: The cat moves automatically, bouncing off walls (currently). Touch controls can be added in `GameView`.
- **Goal**: Find the Dark Matter (Magenta circle).
- **Visuals**: A mesh grid represents the quantum fabric of space-time.
