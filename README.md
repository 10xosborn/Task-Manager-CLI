# Task Manager CLI

A simple command-line interface for managing your daily tasks, built with Java and Object-Oriented Programming principles.

## ✨ Features

- **Create** new tasks with automatic timestamping
- **View** all tasks in an organized list
- **Update** task status through three stages: pending → in progress → completed
- **Delete** tasks when no longer needed

## 🚀 Quick Start

### Prerequisites

- Java Development Kit (JDK) 8 or higher

### Installation & Running

1. **Compile the program:**
   ```bash
   javac src/*.java
   ```

2. **Run the application:**
   ```bash
   java -cp src Main
   ```

3. **Start managing your tasks** using the interactive menu

## 📂 Project Structure

```
Task Manager CLI/
├── Task.java          # Data model for individual tasks
├── TaskManager.java   # Business logic for managing tasks
├── CLI.java           # User interface and interaction
└── Main.java          # Application entry point
```

## 🎯 Usage Example

```
📌 TASK MANAGER CLI
========================================
1. ➕ Create a new task
2. 📋 List all tasks
3. 🔄 Update task status
4. 🗑️  Delete a task
5. ❌ Exit
========================================
Choose an option (1-5): 1

📝 Enter task title: Buy groceries
✅ Task created successfully!
```

## 🏗️ Architecture Overview

### Task.java
- Represents a single task with properties: ID, title, status, and creation date
- Implements encapsulation through getters and setters
- Validates status changes to maintain data integrity

### TaskManager.java
- Manages task collection using ArrayList
- Provides CRUD operations (Create, Read, Update, Delete)
- Generates unique IDs for each task automatically

### CLI.java
- Handles all user input and output operations
- Displays interactive menu and task information
- Delegates business logic to TaskManager

### Main.java
- Application entry point
- Initializes TaskManager and CLI instances
- Launches the application

## 🎓 OOP Concepts Demonstrated

| Concept | Implementation |
|---------|----------------|
| **Encapsulation** | Private fields with public getters/setters |
| **Single Responsibility** | Each class has one clear, focused purpose |
| **Composition** | CLI and TaskManager utilize Task objects |
| **Abstraction** | Complex logic hidden behind simple menu interface |

## 🔮 Future Enhancements

- [ ] Persistent storage (save tasks to file/database)
- [ ] Priority levels for tasks
- [ ] Due dates and reminders
- [ ] Task categories/tags
- [ ] Search and filter functionality
- [ ] Task sorting options
- [ ] Color-coded status indicators

## 📄 License

MIT License

## 👤 Author

Osborn Tulasi

**Built with ☕ and Java**