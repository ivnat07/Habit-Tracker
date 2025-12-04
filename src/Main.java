import java.util.*;
import java.io.*;
import java.nio.file.*;

public class Main {
    private static Map<String, Boolean> habits = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);
    private static final String HABITS_FILE = "habits.txt";
    
    public static void main(String[] args) {
        System.out.println("=== Simple Habit Tracker ===");
        
        // Load habits from file on startup
        loadHabitsFromFile();
        
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    addHabit();
                    break;
                case "2":
                    markHabitDone();
                    break;
                case "3":
                    viewHabits();
                    break;
                case "4":
                    resetAllForNewDay();
                    break;
                case "5":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Add habit");
        System.out.println("2. Mark habit as done (today)");
        System.out.println("3. View all habits");
        System.out.println("4. Reset all for new day");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }
    
    private static void addHabit() {
        System.out.print("Enter habit name: ");
        String habitName = scanner.nextLine().trim();
        
        if (habitName.isEmpty()) {
            System.out.println("Habit name cannot be empty.");
            return;
        }
        
        if (habits.containsKey(habitName)) {
            System.out.println("Habit already exists!");
            return;
        }
        
        habits.put(habitName, false);
        System.out.println("Habit '" + habitName + "' added successfully!");
        saveHabitsToFile();
    }
    
    private static void markHabitDone() {
        if (habits.isEmpty()) {
            System.out.println("No habits found. Add a habit first.");
            return;
        }
        
        System.out.print("Enter habit name: ");
        String habitName = scanner.nextLine().trim();
        
        if (!habits.containsKey(habitName)) {
            System.out.println("Habit not found!");
            return;
        }
        
        if (habits.get(habitName)) {
            System.out.println("Habit already marked as done today!");
        } else {
            habits.put(habitName, true);
            System.out.println("Habit '" + habitName + "' marked as done for today!");
            saveHabitsToFile();
        }
    }
    
    private static void viewHabits() {
        if (habits.isEmpty()) {
            System.out.println("No habits found. Add a habit first.");
            return;
        }
        
        System.out.println("\n--- Your Habits ---");
        
        for (Map.Entry<String, Boolean> entry : habits.entrySet()) {
            String habitName = entry.getKey();
            boolean isDone = entry.getValue();
            
            System.out.println("• " + habitName + ": " + (isDone ? "✓ Done" : "✗ Not done"));
        }
    }
    
    private static void resetAllForNewDay() {
        if (habits.isEmpty()) {
            System.out.println("No habits found. Add a habit first.");
            return;
        }
        
        for (String habitName : habits.keySet()) {
            habits.put(habitName, false);
        }
        
        System.out.println("All habits have been reset for the new day!");
        saveHabitsToFile();
    }
    
    private static void saveHabitsToFile() {
        try {
            Path filePath = Paths.get(HABITS_FILE);
            try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
                for (Map.Entry<String, Boolean> entry : habits.entrySet()) {
                    writer.write(entry.getKey() + ":" + entry.getValue());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Error saving habits to file: " + e.getMessage());
        }
    }
    
    private static void loadHabitsFromFile() {
        try {
            Path filePath = Paths.get(HABITS_FILE);
            if (Files.exists(filePath)) {
                try (BufferedReader reader = Files.newBufferedReader(filePath)) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        line = line.trim();
                        if (!line.isEmpty()) {
                            String[] parts = line.split(":", 2);
                            if (parts.length == 2) {
                                String habitName = parts[0];
                                boolean isDone = Boolean.parseBoolean(parts[1]);
                                habits.put(habitName, isDone);
                            }
                        }
                    }
                }
                System.out.println("Habits loaded from file.");
            }
        } catch (IOException e) {
            System.err.println("Error loading habits from file: " + e.getMessage());
        }
    }
    
}
