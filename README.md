# Compose Learning App for Middle Schoolers

An interactive Android app designed to teach middle school students the fundamentals of Jetpack Compose through hands-on building and experimentation.

## What Students Will Build

1. **Interactive Robot** - A clickable robot that "wakes up" when tapped
2. **Social Media ID Card** - A profile card with a working follow button

## What Students Will Learn

- UI Layouts (Row, Column, Box)
- Visual properties (Modifiers for size, color, clickability)
- State management (making things interactive)
- Real-world app patterns

## Quick Start

### For Teachers
1. Open project in Android Studio
2. Run the app on emulator or device
3. Follow the [TEACHER-GUIDE.md](TEACHER-GUIDE.md) for lesson plans

### For Students
1. Launch the app
2. Choose a lesson from the main menu
3. Follow along with [STUDENT-WORKBOOK.md](STUDENT-WORKBOOK.md)

## Documentation

- **[QUICK-START.md](QUICK-START.md)** - Setup and basic usage
- **[TEACHER-GUIDE.md](TEACHER-GUIDE.md)** - Complete lesson plans and teaching tips
- **[STUDENT-WORKBOOK.md](STUDENT-WORKBOOK.md)** - Student exercises and challenges
- **[HANDBOOK.md](HANDBOOK.md)** - Technical reference

## Project Structure

```
app/src/main/java/com/sjy/learningcompose/
├── MainActivity.kt          # App entry point
├── Navigation.kt            # Screen navigation
├── MainMenuScreen.kt        # Main menu
├── RobotScreen.kt          # Lesson 1: Build the Robot
└── ProfileCardScreen.kt    # Lesson 2: Create ID Card
```

## Requirements

- Android Studio Hedgehog or newer
- Android SDK 24+
- Kotlin 1.9+
- Jetpack Compose

## Features

- Simple navigation between lessons
- Interactive components with state
- Preview functions for each component
- Clean, beginner-friendly code
- No external dependencies beyond Compose

## Teaching Philosophy

This app follows the "What is it?" → "I built it!" approach:
1. Show the finished component
2. Explain what it does
3. Let students modify and experiment
4. Build understanding through interaction

## License

Copyright (c) 2026 Sanjaya Inc. All rights reserved.

## Support

For questions or issues:
1. Check the documentation files
2. Review the code comments
3. Consult the troubleshooting section in QUICK-START.md

---

Built with ❤️ for middle school learners
