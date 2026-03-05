# Student Workbook: Build Your Own App!

## Welcome! 🎉

You're going to build two cool things today:
1. An interactive robot that wakes up when you tap it
2. A social media profile card with a follow button

## Getting Started

### Opening the App
1. Open Android Studio
2. Find the Preview panel on the right side
3. This is your "Magic Mirror" - it shows what you're building!

## Lesson 1: Build the Robot 🤖

### The Robot Parts

Your robot has these parts:
- **Head** (gray box)
- **Eyes** (two circles that change color)
- **Mouth** (red rectangle)
- **Body** (big gray rectangle)
- **Arms** (two dark gray rectangles on the sides)
- **Legs** (two dark gray rectangles at the bottom)

### Understanding Layouts

**Column = Ladder** 📏
Things go from top to bottom, one above the other.

**Row = Train** 🚂
Things go side-by-side, left to right.

**Box = Layer** 📦
You can put things inside and add a background.

### The Robot's Brain 🧠

The robot has a memory called `isAwake`:
- `true` = Robot is awake (cyan eyes)
- `false` = Robot is asleep (black eyes)

When you click the head, it switches!

### Challenge Time! 🎯

Try these changes:

**Challenge 1: Change Eye Color**
Find: `Color.Cyan`
Change to: `Color.Green` or `Color.Yellow` or `Color.Magenta`

**Challenge 2: Make the Head Bigger**
Find: `.size(200.dp)`
Change to: `.size(250.dp)` or `.size(300.dp)`

**Challenge 3: Change Body Color**
Find: `Color.Gray` (in RobotBody)
Change to: Any color you like!

**Challenge 4: Add More Space**
Find: `Spacer(Modifier.height(20.dp))`
Change to: `Spacer(Modifier.height(40.dp))`

## Lesson 2: Create ID Card 💳

### What's in the Card?

- **Name** (big white text)
- **Verified Badge** (tiny cyan circle)
- **Bio** (smaller gray text)
- **Follow Button** (changes when clicked)

### The Button's Brain 🧠

The card remembers if you're following:
- `isFollowing = false` → Shows "Follow" (blue button)
- `isFollowing = true` → Shows "Following" (gray button)

### Challenge Time! 🎯

**Challenge 1: Change the Name**
Find: `"JOSEPH SANJAYA"`
Change to: Your name!

**Challenge 2: Change the Bio**
Find: `"Android Engineer & Lego Builder"`
Change to: Something about you!

**Challenge 3: Change Card Color**
Find: `Color.DarkGray` (in the Box background)
Change to: `Color.Blue` or `Color(0xFF2C3E50)`

**Challenge 4: Change Button Colors**
Find: `containerColor = if (isFollowing) Color.Gray else Color.Blue`
Try: Different colors for each state!

## Color Options 🎨

You can use these colors:
- `Color.Red`
- `Color.Blue`
- `Color.Green`
- `Color.Yellow`
- `Color.Cyan`
- `Color.Magenta`
- `Color.Gray`
- `Color.LightGray`
- `Color.DarkGray`
- `Color.Black`
- `Color.White`

Or create custom colors:
- `Color(0xFFFF5733)` (orange)
- `Color(0xFF9B59B6)` (purple)
- `Color(0xFF3498DB)` (light blue)

## Size Guide 📏

Sizes use `dp` (density-independent pixels):
- Small: `20.dp` to `50.dp`
- Medium: `50.dp` to `150.dp`
- Large: `150.dp` to `300.dp`

## Tips & Tricks 💡

**Tip 1: Save Your Work**
Press `Ctrl + S` (Windows) or `Cmd + S` (Mac) often!

**Tip 2: See Your Changes**
After changing code, the Preview updates automatically!

**Tip 3: Fix Red Underlines**
Red underlines mean there's a mistake. Common fixes:
- Check spelling
- Make sure you closed all `{` with `}`
- Make sure you closed all `(` with `)`

**Tip 4: Run on Your Phone**
Click the green play button to see it on a real device!

## Vocabulary 📚

- **Composable**: A building block for your UI
- **Modifier**: Changes how something looks or behaves
- **State**: Memory that makes things interactive
- **Preview**: Shows your UI without running the app
- **dp**: A unit for sizes that works on all screens

## What You Learned Today ✅

- How to arrange things with Row and Column
- How to change colors and sizes
- How to make things clickable
- How to use State to remember things
- How real apps work!

## Next Steps 🚀

Want to learn more? Try:
1. Add more robot parts
2. Create your own screen
3. Make the robot do different things when clicked
4. Add more buttons to the ID card

## Notes Section 📝

Use this space to write down:
- Cool things you discovered
- Questions you have
- Ideas for your own app

---

Great job! You're now a Compose developer! 🎉
