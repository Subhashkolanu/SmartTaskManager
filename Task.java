import java.time.LocalDate;

public class Task {
    private String title;
    private String description;
    private LocalDate deadline;
    private int priority;
    private boolean isCompleted;

    public Task(String title, String description, LocalDate deadline, int priority) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.priority = priority;
        this.isCompleted = false;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getDeadline() { return deadline; }
    public int getPriority() { return priority; }
    public boolean isCompleted() { return isCompleted; }
    public void markCompleted() { this.isCompleted = true; }
    public void setDescription(String desc) { this.description = desc; }
    public void setDeadline(LocalDate d) { this.deadline = d; }
    public void setPriority(int p) { this.priority = p; }

    @Override
    public String toString() {
        return String.format("[%s] %s (Priority: %d, Due: %s)%n    %s",
                isCompleted ? "✔" : "✗",
                title,
                priority,
                deadline,
                description == null || description.isBlank() ? "" : description);
    }
}