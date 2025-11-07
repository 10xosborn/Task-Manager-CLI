import java.util.Scanner;

public class CLI {
    private final TaskManager taskManager;
    private final Scanner scanner;
    private boolean running;
    
    // Constructor - initialize CLI with a TaskManager
    public CLI(TaskManager taskManager) {
        this.taskManager = taskManager;
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    // Display the main menu
    private void displayMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("📌 TASK MANAGER CLI");
        System.out.println("=".repeat(40));
        System.out.println("1. ➕ Create a new task");
        System.out.println("2. 📋 List all tasks");
        System.out.println("3. 🔄 Update task status");
        System.out.println("4. 🗑️  Delete a task");
        System.out.println("5. ❌ Exit Task Manager");
        System.out.print("Choose an option (1-5): ");
    }

    // Get user choice
    private int getUserChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear newline from input buffer
            return choice;
        } catch (Exception e) {
            scanner.nextLine(); // clear invalid input
            System.out.println("❌ Invalid input! Please enter a number between 1-5.");
            return -1;
        }
    }

    // Helper method to get integer input safely
    private int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int value = scanner.nextInt();
            scanner.nextLine(); // clear newline
            return value;
        } catch (Exception e) {
            scanner.nextLine(); // clear invalid input
            System.out.println("❌ Invalid input! Please enter a valid number.");
            return -1;
        }
    }

    // Handle task creation
    private void handleCreateTask() {
        System.out.println("📝 Enter Task title: ");
        String title = scanner.nextLine();
        try {
            taskManager.addTask(title);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    // Handle task listing
    private void handleListTasks() {
        taskManager.displayAllTasks();
    }

    // Handle task status update
    private void handleUpdateTask() {
        int id = getIntInput("\n🆔 Enter Task ID to update: ");
        if (id == -1) {
            return; // Invalid input, exit method
        }

        System.out.println("\n📌 Choose new status:");
        System.out.println("1. pending");
        System.out.println("2. in-progress");
        System.out.println("3. completed");
        
        int statusChoice = getIntInput("Enter choice (1-3): ");
        if (statusChoice == -1) {
            return; // Invalid input, exit method
        }

        String newStatus = switch (statusChoice) {
            case 1 -> "pending";
            case 2 -> "in-progress";
            case 3 -> "completed";
            default -> {
                System.out.println("❌ Invalid choice! Please select 1, 2, or 3.");
                yield null;
            }
        };

        if (newStatus != null) {
            taskManager.updateTaskStatus(id, newStatus);
        }
    }

    // Handle task deletion
    private void handleDeleteTask() {
        int id = getIntInput("\n🆔 Enter task ID to delete: ");
        if (id == -1) {
            return; // Invalid input, exit method
        }
        
        System.out.println("⚠️  Are you sure you want to delete this task? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("y") || confirm.equals("yes")) {
            taskManager.deleteTask(id);
        } else {
            System.out.println("❌ Deletion cancelled.");
        }
    }

    // Main run loop
    public void start() {
        System.out.println("\n🎉 Welcome To Task Manager CLI!");
        
        while (running) {
            displayMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1 -> handleCreateTask();
                case 2 -> handleListTasks();
                case 3 -> handleUpdateTask();
                case 4 -> handleDeleteTask();
                case 5 -> {
                    running = false;
                    System.out.println("\n👋 Thank you for using Task Manager!");
                }
                default -> System.out.println("❌ Invalid option! Please try again.");
            }
        }
    }
}