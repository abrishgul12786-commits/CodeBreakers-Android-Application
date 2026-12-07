# CodeBreakers – Hack the System

## Android Application Development – Assignment 2

**CodeBreakers** is a cyberpunk-themed Android application designed to make learning Python programming more interactive and engaging. It combines a programming puzzle game with a Python learning module, user authentication, profile management, and achievements.

## Features

### 1. User Authentication
- Splash screen
- Login
- User registration
- Forgot password
- Reset password
- Local authentication using SharedPreferences

### 2. Dashboard
- Central navigation screen
- Access to the game, Python learning, profile, and achievements
- Logout functionality

### 3. Python Learning Module
- Seven progressive learning missions
- Python concepts explained through lessons
- Interactive multiple-choice and code-prediction challenges
- Hints and explanations
- XP rewards
- Sequential mission unlocking
- Local progress saving

### 4. Profile Management
- Displays user information
- Uses locally stored registration details

### 5. Achievements
- Displays earned XP
- Tracks completed missions
- Shows achievement badges
- Displays learning progress

### 6. CodeBreakers Game
- Cyberpunk-inspired programming puzzle experience
- Programming challenges
- Mission progression
- XP-based rewards

## Technologies Used

- **Programming Language:** Java
- **UI Design:** XML
- **IDE:** Android Studio
- **Platform:** Android
- **Local Storage:** SharedPreferences
- **Navigation:** Explicit Intents

## Project Structure

```text
CodeBreakerProject/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/codebreakerproject/
│           │       ├── MainActivity.java
│           │       ├── SplashActivity.java
│           │       ├── LoginActivity.java
│           │       ├── RegisterActivity.java
│           │       ├── ForgotPasswordActivity.java
│           │       ├── ResetPasswordActivity.java
│           │       ├── DashboardActivity.java
│           │       ├── ProfileActivity.java
│           │       ├── LearningActivity.java
│           │       ├── LessonActivity.java
│           │       └── AchievementsActivity.java
│           │
│           ├── res/
│           │   └── layout/
│           │       └── XML layout files
│           │
│           └── AndroidManifest.xml
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Installation and Setup

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Allow Gradle to sync.
4. Connect an Android device or start an emulator.
5. Click the **Run** button to launch the application.

## Data Storage

The application uses Android SharedPreferences for local storage of demo authentication information, user details, XP, unlocked missions, and completed mission status.

**Note:** Authentication and password reset are implemented as a local demonstration and do not use a real online authentication service or email verification.

## Learning Objectives

- Understanding Android application development using Java and XML.
- Implementing multiple activities and screen navigation.
- Working with layouts and UI components.
- Using SharedPreferences for local data storage.
- Implementing input validation and click listeners.
- Creating an interactive educational application.

## Developer

**Project:** CodeBreakers – Hack the System  
**Course:** Android Application Development  
**Assignment:** 2

---

