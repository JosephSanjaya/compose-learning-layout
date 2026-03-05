# Teacher Guide: Compose Learning App

## Overview
This app teaches middle schoolers Android Compose through two interactive lessons. Students learn by building and interacting with UI components.

## Lesson Structure

### Lesson 1: Build the Robot (40 minutes)
**Concepts:** Layouts (Row/Column), Modifiers, State, Interactivity

**Teaching Flow:**
1. Open `RobotScreen.kt` in Android Studio
2. Show the Preview panel (right side of screen)
3. Explain each robot part using the individual previews

**Key Teaching Points:**
- **Box:** A container that can hold things and have a background
- **Row:** Arranges items side-by-side (like a train)
- **Column:** Arranges items top-to-bottom (like a ladder)
- **Modifier:** Changes how things look (size, color, clickable)
- **State:** The robot's memory (remembers if it's awake or asleep)

**Interactive Demo:**
1. Run the app on emulator/device
2. Navigate to "Build the Robot"
3. Click the robot's head - eyes change color!
4. Explain: `isAwake` switches between true/false

**Challenge Activities:**
- Change eye colors (Color.Cyan to Color.Green)
- Make the head bigger (200.dp to 250.dp)
- Change body colors
- Add more spacing between parts

### Lesson 2: Create ID Card (40 minutes)
**Concepts:** Text, Button, State Management, Real-world UI

**Teaching Flow:**
1. Open `ProfileCardScreen.kt`
2. Show how it looks like a social media profile
3. Explain each component

**Key Teaching Points:**
- **Text:** Displays words with different sizes and styles
- **Button:** Something you can tap to trigger an action
- **State in Action:** Button changes based on `isFollowing`
- **Real Apps:** This is how Instagram/Twitter work!

**Interactive Demo:**
1. Run the app
2. Navigate to "Create ID Card"
3. Click "Follow" button - it changes to "Following"
4. Click again - it changes back

**Challenge Activities:**
- Change the name to student's name
- Change the bio text
- Change button colors
- Modify the card background color

## Preview Functions Guide

Each component has a preview for teaching:

**Robot Parts:**
- `RobotEyePreview` - Shows awake vs asleep eyes
- `RobotMouthPreview` - The red mouth
- `RobotBodyPreview` - The gray body
- `RobotArmPreview` - Both arms
- `RobotLegPreview` - Both legs
- `RobotScreenPreview` - Complete robot

**Other Screens:**
- `MainMenuScreenPreview` - The menu
- `ProfileCardScreenPreview` - The ID card

## Common Student Questions

**Q: Why do we need `remember`?**
A: It's like the robot's brain - it remembers things even when the screen updates.

**Q: What does `!isAwake` mean?**
A: The `!` means "opposite" - if awake is true, make it false. If false, make it true.

**Q: Why use `Spacer`?**
A: It's an invisible ghost that pushes things apart to create space.

**Q: What's the difference between Row and Column?**
A: Row is horizontal (→), Column is vertical (↓).

## Troubleshooting

**Preview not showing:**
- Click "Build & Refresh" button in preview panel
- Check for red error underlines in code

**App crashes:**
- Make sure Android Studio is up to date
- Rebuild project: Build → Rebuild Project

**Colors not changing:**
- Check spelling: `Color.Cyan` not `Color.cyan`
- Make sure inside the correct `Modifier`

## Extension Activities

**For Advanced Students:**
1. Add more robot parts (antenna, buttons on body)
2. Create their own profile card with custom colors
3. Add more states (robot expressions: happy, sad, surprised)
4. Create a third lesson screen

## Assessment Ideas

**Understanding Check:**
- Can student explain what Row vs Column does?
- Can student change a color and predict the result?
- Can student explain what happens when you click the robot?

**Practical Assessment:**
- Give student a new color and ask them to apply it
- Ask student to make the robot bigger
- Have student add their own text to the ID card

## Time Management

**90-Minute Session:**
- 0-10 min: Introduction and app overview
- 10-40 min: Lesson 1 (Robot)
- 40-50 min: Break
- 50-80 min: Lesson 2 (ID Card)
- 80-90 min: Free exploration and questions

**60-Minute Session:**
- Choose one lesson only
- 0-5 min: Introduction
- 5-50 min: Main lesson
- 50-60 min: Challenges and exploration
