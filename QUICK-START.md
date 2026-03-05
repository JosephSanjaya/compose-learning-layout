# Quick Start Guide

## For Teachers

### Setup (5 minutes)
1. Open Android Studio
2. Open this project
3. Wait for Gradle sync to complete
4. Click "Run" or show Preview panel

### Running the App
- **On Emulator:** Click green play button → Select emulator
- **On Device:** Connect phone via USB → Enable USB debugging → Click play button
- **Preview Only:** Open any screen file → View Preview panel on right

### File Structure
```
app/src/main/java/com/sjy/learningcompose/
├── MainActivity.kt          (App entry point)
├── Navigation.kt            (Screen navigation logic)
├── MainMenuScreen.kt        (Main menu with 2 buttons)
├── RobotScreen.kt          (Lesson 1: Interactive robot)
└── ProfileCardScreen.kt    (Lesson 2: ID card)
```

### Teaching Order
1. Show `MainMenuScreen` - explain navigation
2. Open `RobotScreen.kt` - teach layouts and state
3. Open `ProfileCardScreen.kt` - teach text and buttons

## For Students

### How to Use This App

**Step 1: Run the App**
- Click the green play button at the top
- Wait for the app to open

**Step 2: Choose a Lesson**
- Tap "1. Build the Robot" for Lesson 1
- Tap "2. Create ID Card" for Lesson 2

**Step 3: Interact**
- **Robot:** Tap the gray head to wake up the robot
- **ID Card:** Tap the Follow button to follow/unfollow

**Step 4: Explore the Code**
- Open the file in Android Studio
- Look at the Preview panel
- Try changing colors and sizes!

### Quick Edits to Try

**Make the robot's eyes green:**
```kotlin
val eyeColor = if (isAwake) Color.Green else Color.Black
```

**Change your name on the ID card:**
```kotlin
Text(text = "YOUR NAME HERE", ...)
```

**Make the robot head bigger:**
```kotlin
.size(250.dp)  // was 200.dp
```

## Troubleshooting

**Problem:** Preview not showing
**Solution:** Click "Build & Refresh" in preview panel

**Problem:** Red underlines in code
**Solution:** Check for typos, missing brackets, or wrong color names

**Problem:** App won't run
**Solution:** Build → Rebuild Project

**Problem:** Changes not appearing
**Solution:** Save file (Ctrl+S / Cmd+S) and wait for preview to update

## Keyboard Shortcuts

- **Save:** `Ctrl + S` (Windows) or `Cmd + S` (Mac)
- **Run App:** `Shift + F10` (Windows) or `Ctrl + R` (Mac)
- **Format Code:** `Ctrl + Alt + L` (Windows) or `Cmd + Option + L` (Mac)

## Need Help?

1. Check the red underlines - they show errors
2. Read the error message at the bottom
3. Ask your teacher
4. Check STUDENT-WORKBOOK.md for examples

## Preview Functions

Each component has a preview you can view:
- `RobotEyePreview`
- `RobotMouthPreview`
- `RobotBodyPreview`
- `RobotArmPreview`
- `RobotLegPreview`
- `RobotScreenPreview`
- `ProfileCardScreenPreview`
- `MainMenuScreenPreview`

To see a preview: Open the file → Find the preview function → Look at Preview panel

## Success Checklist ✓

- [ ] App runs without errors
- [ ] Can navigate between screens
- [ ] Robot eyes change when clicked
- [ ] Follow button works on ID card
- [ ] Can see all previews
- [ ] Made at least one color change
- [ ] Made at least one size change

You're ready to start learning! 🚀
