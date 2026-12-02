import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final String SAVE_FILE = "tasks.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        // Load existing tasks on startup
        manager.loadTasksFromFile(SAVE_FILE);

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String raw = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1 -> addNewTask(sc, manager);
                case 2 -> manager.viewAllTasks();
                case 3 -> markComplete(sc, manager);
                case 4 -> deleteTask(sc, manager);
                case 5 -> manager.suggestNextTask();
                case 6 -> manager.saveTasksToFile(SAVE_FILE);
                case 7 -> {
                    // Save before exiting
                    manager.saveTasksToFile(SAVE_FILE);
                    System.out.println("Goodbye!");
                    running = false;
                }
                case 8 -> manager.showStats();
                case 9 -> editTask(sc, manager);
                default -> System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n===== Smart Task Manager =====");
        System.out.println("1. Add new task");
        System.out.println("2. View all tasks");
        System.out.println("3. Mark task complete");
        System.out.println("4. Delete task");
        System.out.println("5. Suggest next task");
        System.out.println("6. Save tasks");
        System.out.println("7. Save & Exit");
        System.out.println("8. View stats");
        System.out.println("9. Edit a task");
    }

    private static void addNewTask(Scanner sc, TaskManager manager) {
        System.out.print("Enter title: ");
        String title = sc.nextLine().trim();
        System.out.print("Enter description (or leave blank): ");
        String desc = sc.nextLine().trim();
        LocalDate date;
        while (true) {
            System.out.print("Enter deadline (YYYY-MM-DD): ");
            String dateStr = sc.nextLine().trim();
            try {
                date = LocalDate.parse(dateStr);
                break;
            } catch (Exception e) {
                System.out.println("Invalid date format. Try again.");
            }
        }
        int priority;
        while (true) {
            System.out.print("Enter priority (1-5, 5 is highest): ");
            String pStr = sc.nextLine().trim();
            try {
                priority = Integer.parseInt(pStr);
                if (priority < 1 || priority > 5) throw new NumberFormatException();
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid priority. Enter a number from 1 to 5.");
            }
        }
        manager.addTask(new Task(title, desc, date, priority));
    }

    private static void markComplete(Scanner sc, TaskManager manager) {
        System.out.print("Enter title to mark complete: ");
        String title = sc.nextLine();
        manager.markTaskComplete(title);
    }

    private static void deleteTask(Scanner sc, TaskManager manager) {
        System.out.print("Enter title to delete: ");
        String title = sc.nextLine();
        manager.deleteTask(title);
    }

    private static void editTask(Scanner sc, TaskManager manager) {
        System.out.print("Enter title of the task to edit: ");
        String title = sc.nextLine();
        Task t = manager.findTaskByTitle(title);
        if (t == null) {
            System.out.println("Task not found.");
            return;
        }
        System.out.println("Editing task: " + t.getTitle());
        System.out.print("New description (leave blank to keep): ");
        String desc = sc.nextLine();
        if (!desc.isBlank()) t.setDescription(desc);

        System.out.print("New deadline (YYYY-MM-DD) (leave blank to keep): ");
        String d = sc.nextLine().trim();
        if (!d.isEmpty()) {
            try {
                LocalDate newDate = LocalDate.parse(d);
                t.setDeadline(newDate);
            } catch (Exception e) {
                System.out.println("Invalid date input. Deadline not changed.");
            }
        }

        System.out.print("New priority (1-5) (leave blank to keep): ");
        String p = sc.nextLine().trim();
        if (!p.isEmpty()) {
            try {
                int newP = Integer.parseInt(p);
                if (newP >= 1 && newP <= 5) t.setPriority(newP);
                else System.out.println("Invalid priority. Priority not changed.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid priority. Priority not changed.");
            }
        }

        System.out.print("Mark completed? (y/n, leave blank to keep): ");
        String comp = sc.nextLine().trim().toLowerCase();
        if (comp.equals("y") || comp.equals("yes")) t.markCompleted();

        System.out.println("Task updated.");
    }
}