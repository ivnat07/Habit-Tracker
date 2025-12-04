# Simple Habit Tracker

A command-line application for tracking daily habits with persistent file storage. This Java application allows you to add habits, mark them as completed, view your progress, and reset them for a new day.

## Features

- ✅ **Add Habits**: Create and manage multiple habits
- ✅ **Track Progress**: Mark habits as done for the current day
- ✅ **View Status**: See all your habits and their completion status
- ✅ **Daily Reset**: Reset all habits for a new day
- ✅ **Persistent Storage**: All habit data is automatically saved to a file and loaded on startup

## Requirements

- Java Development Kit (JDK) 8 or higher
- A terminal/command prompt

## Compilation and Execution

### Compile the program:
```bash
javac src/Main.java
```

### Run the program:
```bash
java -cp src Main
```

## Usage

When you start the application, you'll see a menu with the following options:

```
--- Menu ---
1. Add habit
2. Mark habit as done (today)
3. View all habits
4. Reset all for new day
5. Exit
```

### Adding a Habit
1. Select option `1` from the menu
2. Enter the name of the habit you want to track
3. The habit will be added and automatically saved to the file

### Marking a Habit as Done
1. Select option `2` from the menu
2. Enter the name of the habit you completed
3. The habit will be marked as done for today and saved

### Viewing All Habits
1. Select option `3` from the menu
2. You'll see a list of all your habits with their status:
   - ✓ Done - Habit completed today
   - ✗ Not done - Habit not yet completed today

### Resetting for a New Day
1. Select option `4` from the menu
2. All habits will be reset to "Not done" status
3. Use this at the start of each new day

### Exiting the Program
1. Select option `5` from the menu
2. The program will exit, and all your data will be saved

## File Structure

```
FirstCursorProject/
├── src/
│   └── Main.java          # Main application source code
├── habits.txt             # Data file (auto-generated)
└── README.md              # This documentation
```

## Data Persistence

The application automatically saves all habit data to a file named `habits.txt` in the project root directory. This file is:

- **Created automatically** when you first add a habit
- **Updated automatically** whenever you:
  - Add a new habit
  - Mark a habit as done
  - Reset all habits for a new day
- **Loaded automatically** when you start the program

### File Format

The `habits.txt` file stores habits in a simple text format:
```
habitName:true
habitName:false
```

Each line represents one habit:
- The habit name (before the colon)
- The completion status: `true` (done) or `false` (not done)

**Note**: You can manually edit this file if needed, but be careful to maintain the correct format.

## Code Structure

The application consists of the following main components:

- **`main()`**: Entry point that displays the menu and handles user input
- **`addHabit()`**: Adds a new habit to the tracker
- **`markHabitDone()`**: Marks a habit as completed for the day
- **`viewHabits()`**: Displays all habits and their status
- **`resetAllForNewDay()`**: Resets all habits to "not done" status
- **`saveHabitsToFile()`**: Saves the current habit data to `habits.txt`
- **`loadHabitsFromFile()`**: Loads habit data from `habits.txt` on startup

## Error Handling

The application includes error handling for:
- Empty habit names
- Duplicate habit names
- File I/O errors (with error messages)
- Invalid menu choices

## Example Session

```
=== Simple Habit Tracker ===
Habits loaded from file.

--- Menu ---
1. Add habit
2. Mark habit as done (today)
3. View all habits
4. Reset all for new day
5. Exit
Choose an option: 1
Enter habit name: Exercise
Habit 'Exercise' added successfully!

--- Menu ---
...
Choose an option: 2
Enter habit name: Exercise
Habit 'Exercise' marked as done for today!

--- Menu ---
...
Choose an option: 3

--- Your Habits ---
• Reading: ✗ Not done
• Running: ✓ Done
• Exercise: ✓ Done
```

## Notes

- Habit names are case-sensitive
- You cannot add duplicate habit names
- All changes are automatically saved to the file system
- The program must be run from the project root directory for the file path to work correctly

## License

This is a simple educational project. Feel free to use and modify as needed.

