import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private final int id;
    private String title;
    private String status; // "pending", "in-progress", "completed"
    private final LocalDateTime createdAt;

    //Constructor - Creating a new task object
    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.status = "pending"; //For default task status
        this.createdAt = LocalDateTime.now();
    }

    //Getters - methods to read the task data
    public int getID() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getStatus() {
        return status;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    //Setters - Methods to modify the task data
    public void setTitle(String title) {
        //Validate that only valid titles are set
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty! Must provide a title");
        }
        this.title = title;   
    }

    public void setStatus(String status) {
        //Validate that only valid statuses are set
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be undefined or null");
        }
        
        String normalizedStatus = status.trim().toLowerCase();

        if (normalizedStatus.equals("pending") ||
            normalizedStatus.equals("in-progress") ||
            normalizedStatus.equals("completed")) {
            this.status = normalizedStatus;
        } else {
            throw new IllegalArgumentException(
                "Invalid status! Status must either be 'pending', 'in-progress' or 'completed'"
            );
        }
    }

    //Method to display task information
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return String.format("[ID: %d] Title: %s | Status: %s | Created: %s", id, title, status, createdAt.format(formatter));
    }
}