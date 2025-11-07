import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private final List<Task> tasks; // ArrayList to store task objects
    private int nextId; // Counter for generating unique IDs

    // Constructor - initialize the TaskManager
    public TaskManager() {
        this.tasks = new ArrayList<>();
        this.nextId = 1; // Start IDs from 1 
    }

    // Add a new task
    public void addTask(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty! Must provide a title");
        }

        Task newTask = new Task(nextId, title);
        tasks.add(newTask);
        nextId++; // Increment for next task
        System.out.println("✅ Task created successfully!");
    }

    // Get all tasks
    public List<Task> getAllTasks() {
        return tasks;
    }

    // Find a task by ID
    private Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.getID() == id) {
                return task;
            }
        }
        return null; // Not found
    }

    // Update task status
    public void updateTaskStatus(int id, String newStatus) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("❌ Error: Task with ID " + id + " not found!");
            return;
        }
        try {
            task.setStatus(newStatus);
            System.out.println("✅ Task status updated successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }
    
    // Delete a task 
    public void deleteTask(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("❌ Error: Task with ID " + id + " not found!");
            return;
        }
        tasks.remove(task);
        System.out.println("✅ Task deleted successfully!");
    }

    // Display all tasks in a formatted way
    public void displayAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("\n📭 No tasks found!\n");
            return;
        }
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📋 ALL TASKS (" + tasks.size() + " total)");
        System.out.println("=".repeat(80));
        for (Task task : tasks) {
            System.out.println(task);
        }
        System.out.println("=".repeat(80) + "\n");
    }
}