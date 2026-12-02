import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class TaskManager {
    private ArrayList<Task> tasks = new ArrayList<>();

    // ANSI color codes (may not show in some Windows consoles)
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";

    // Delimiter used in file save/load
    private static final String DELIM = " | "; // spaced delimiter for readability

    public void addTask(Task task) {
        tasks.add(task);
        System.out.println("Task added successfully!");
    }

    public void viewAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        // sort by deadline then priority for display
        List<Task> sorted = tasks.stream()
                .sorted(Comparator.comparing(Task::getDeadline).thenComparing((t) -> -t.getPriority()))
                .collect(Collectors.toList());

        for (Task t : sorted) {
            String color = t.isCompleted() ? GREEN :
                    (t.getPriority() >= 4 ? RED : YELLOW);
            System.out.println(color + t + RESET);
        }
    }

    public void markTaskComplete(String title) {
        for (Task t : tasks) {
            if (t.getTitle().equalsIgnoreCase(title)) {
                t.markCompleted();
                System.out.println("Task marked as completed!");
                return;
            }
        }
        System.out.println("Task not found.");
    }

    public void deleteTask(String title) {
        boolean removed = tasks.removeIf(t -> t.getTitle().equalsIgnoreCase(title));
        if (removed) System.out.println("Task deleted.");
        else System.out.println("Task not found.");
    }

    public void saveTasksToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Task t : tasks) {
                // sanitize fields (remove delimiter chars)
                String title = t.getTitle().replace(DELIM, " ");
                String desc = (t.getDescription() == null ? "" : t.getDescription()).replace(DELIM, " ");
                pw.println(title + DELIM + desc + DELIM + t.getDeadline() + DELIM + t.getPriority() + DELIM + t.isCompleted());
            }
            System.out.println("Tasks saved successfully to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    public void loadTasksFromFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("No saved tasks found (" + filename + "). Starting fresh.");
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            tasks.clear();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                // split by delimiter (note: delimiter contains spaces)
                String[] parts = line.split("\\s\\|\\s", -1);
                if (parts.length < 5) continue; // invalid line
                String title = parts[0];
                String desc = parts[1];
                LocalDate deadline = LocalDate.parse(parts[2]);
                int priority = Integer.parseInt(parts[3]);
                boolean completed = Boolean.parseBoolean(parts[4]);

                Task t = new Task(title, desc, deadline, priority);
                if (completed) t.markCompleted();
                tasks.add(t);
            }
            System.out.println("Tasks loaded successfully from " + filename);
        } catch (Exception e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }

    public void suggestNextTask() {
        // ignore tasks already completed
        List<Task> pending = tasks.stream()
                .filter(t -> !t.isCompleted())
                .collect(Collectors.toList());

        if (pending.isEmpty()) {
            System.out.println("No pending tasks to suggest.");
            return;
        }

        LocalDate today = LocalDate.now();

        Task next = Collections.min(pending, Comparator.comparingDouble(t -> {
            long daysLeft = java.time.temporal.ChronoUnit.DAYS.between(today, t.getDeadline());
            if (daysLeft < 0) daysLeft = 0; // overdue = 0 days left
            // weighted score: lower is "better" to pick
            // urgency (daysLeft) has higher weight; priority lowers score when high (so we invert priority)
            return (daysLeft * 0.6) + ((6 - t.getPriority()) * 0.4);
        }));

        System.out.println("=== Next recommended task ===");
        System.out.println(next);
    }

    public void showStats() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to analyze.");
            return;
        }
        long completed = tasks.stream().filter(Task::isCompleted).count();
        double percent = (completed * 100.0) / tasks.size();
        long overdue = tasks.stream().filter(t -> !t.isCompleted() && t.getDeadline().isBefore(LocalDate.now())).count();

        System.out.printf("Total tasks: %d%n", tasks.size());
        System.out.printf("Completed: %d (%.1f%%)%n", completed, percent);
        System.out.printf("Overdue: %d%n", overdue);
    }

    // Optional helper - find task by exact title (case-insensitive)
    public Task findTaskByTitle(String title) {
        for (Task t : tasks) {
            if (t.getTitle().equalsIgnoreCase(title)) return t;
        }
        return null;
    }
}