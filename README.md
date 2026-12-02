# Smart Task Manager

A Java-based task management application featuring both **console-based and JavaFX GUI interfaces**. This project demonstrates Object-Oriented Programming (OOP), JavaFX GUI development, and file handling for persistent task storage.

> **Academic Micro Project**

## Features

- Add new tasks with title, description, deadline and priority.
- View and manage existing tasks.
- Mark tasks as completed.
- Delete tasks.
- Color-coded priority indicators:
  - 🔴 High Priority (5)
  - 🟠 Medium Priority (3–4)
  - 🟢 Low Priority (1–2)
- JavaFX graphical user interface.
- TableView for displaying tasks.
- File-based storage using `tasks.txt`.
- Load previously saved tasks when launching the application.

## Technologies Used

| Technology                  | Purpose                         |
| --------------------------- | ------------------------------- |
| Java                        | Core application development    |
| JavaFX                      | Graphical User Interface        |
| Java File I/O               | Saving and retrieving tasks     |
| Object-Oriented Programming | Application structure and logic |
| Visual Studio Code          | Development environment         |

## Project Structure

```text
SmartTaskManager/
│
├── Main.java
├── Task.java
├── TaskManager.java
├── TaskManagerGUI.java
├── tasks.txt
├── README.md
└── .vscode/
    └── settings.json
```

## Requirements

- JDK 26
- JavaFX SDK 27
- Visual Studio Code
- Extension Pack for Java

## Installation and Execution

### 1. Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
cd SmartTaskManager
```

### 2. Configure JavaFX

Download the JavaFX SDK from:

https://gluonhq.com/products/javafx/

Extract it and configure the JavaFX library path.

### 3. Compile the GUI Application

```bash
javac --module-path "C:\javafx-sdk-27.0.1.1\lib" --add-modules javafx.controls Task.java TaskManagerGUI.java
```

### 4. Run the GUI Application

```bash
java --module-path "C:\javafx-sdk-27.0.1.1\lib" --add-modules javafx.controls TaskManagerGUI
```

**Note:** Update the JavaFX path in the commands if your SDK is installed in a different location.

## Application Usage

1. Launch the Smart Task Manager.
2. Enter the task title and description.
3. Select a deadline.
4. Choose a priority level.
5. Add the task to the task list.
6. Mark tasks as completed or delete them when necessary.
7. Task information is stored in `tasks.txt`.

## Project Team

| S.No. | Student Name                  | Roll Number    |
| ----- | ----------------------------- | -------------- |
| 1     | Karnati Rohith                | 2025DCSBT10469 |
| 2     | Kolanu Sai Subhash            | 2025DCSBT10480 |
| 3     | Katari Chetan Ram             | 2025DCSBT10475 |
| 4     | Kolukonda Jaswanth            | 2025DCSBT10485 |
| 5     | Kakumanu Chandra Sekhar Yadav | 2025DCSBT10429 |
| 6     | Kannekanti Vasu               | 2025DCSBT10455 |

## Academic Context

Developed as a Java Micro Project to demonstrate practical implementation of:

- Object-Oriented Programming
- JavaFX GUI development
- Java File Handling
- Basic task management operations

## Original Project Attribution

This project is based on the original Smart Task Manager implementation by **Het Patel**.

Original Repository: https://github.com/hsp1806/SmartTaskManager

The original author is acknowledged for the foundational implementation. Modifications and additional contributions should be documented separately.

---

**Smart Task Manager — Organize Tasks. Manage Time. Stay Productive.**
