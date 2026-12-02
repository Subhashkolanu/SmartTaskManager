import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.io.*;
import java.time.LocalDate;
import java.util.Scanner;

public class TaskManagerGUI extends Application {

    private ObservableList<Task> tasks = FXCollections.observableArrayList();
    private static final String SAVE_FILE = "tasks.txt";

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Smart Task Manager (GUI)");

        loadTasksFromFile(SAVE_FILE);

        TableView<Task> table = new TableView<>();
        table.setItems(tasks);

        // Table columns
        TableColumn<Task, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<Task, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));

        TableColumn<Task, LocalDate> deadlineCol = new TableColumn<>("Deadline");
        deadlineCol.setCellValueFactory(new PropertyValueFactory<>("deadline"));

        TableColumn<Task, Integer> priorityCol = new TableColumn<>("Priority");
        priorityCol.setCellValueFactory(new PropertyValueFactory<>("priority"));

        TableColumn<Task, String> completedCol = new TableColumn<>("Completed");
        completedCol.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().isCompleted() ? "✔" : "✗"));

        table.getColumns().addAll(titleCol, descCol, deadlineCol, priorityCol, completedCol);

        // Color-code rows by priority
        table.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(Task task, boolean empty) {
                super.updateItem(task, empty);
                if (task == null || empty) {
                    setStyle("");
                } else if (task.getPriority() == 5) {
                    setStyle("-fx-background-color: #ff9999;"); // red
                } else if (task.getPriority() >= 3) {
                    setStyle("-fx-background-color: #ffcc99;"); // orange
                } else {
                    setStyle("-fx-background-color: #99ff99;"); // green
                }
            }
        });

        // Form to add task
        TextField titleField = new TextField();
        titleField.setPromptText("Title");
        TextField descField = new TextField();
        descField.setPromptText("Description");
        DatePicker deadlinePicker = new DatePicker();
        Spinner<Integer> prioritySpinner = new Spinner<>(1, 5, 3);

        Button addBtn = new Button("Add Task");
        addBtn.setOnAction(e -> {
            String title = titleField.getText().trim();
            String desc = descField.getText().trim();
            LocalDate deadline = deadlinePicker.getValue();
            int priority = prioritySpinner.getValue();

            if (title.isEmpty() || deadline == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Title and Deadline required!");
                alert.show();
                return;
            }

            tasks.add(new Task(title, desc, deadline, priority));
            titleField.clear();
            descField.clear();
            deadlinePicker.setValue(null);
            prioritySpinner.getValueFactory().setValue(3);
        });

        Button completeBtn = new Button("Mark Complete");
        completeBtn.setOnAction(e -> {
            Task selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) selected.markCompleted();
            table.refresh();
        });

        Button deleteBtn = new Button("Delete Task");
        deleteBtn.setOnAction(e -> {
            Task selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) tasks.remove(selected);
        });

        HBox form = new HBox(10, titleField, descField, deadlinePicker, prioritySpinner, addBtn, completeBtn, deleteBtn);
        VBox root = new VBox(10, table, form);
        root.setPadding(new javafx.geometry.Insets(10));

        Scene scene = new Scene(root, 900, 400);
        primaryStage.setScene(scene);
        primaryStage.show();

        // Save tasks on exit
        primaryStage.setOnCloseRequest(event -> saveTasksToFile(SAVE_FILE));
    }

    private void saveTasksToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Task t : tasks) {
                pw.println(t.getTitle() + " | " + t.getDescription() + " | " + t.getDeadline() + " | " +
                        t.getPriority() + " | " + t.isCompleted());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadTasksFromFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) return;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split("\\s\\|\\s");
                if (parts.length < 5) continue;
                String title = parts[0];
                String desc = parts[1];
                LocalDate deadline = LocalDate.parse(parts[2]);
                int priority = Integer.parseInt(parts[3]);
                boolean completed = Boolean.parseBoolean(parts[4]);
                Task t = new Task(title, desc, deadline, priority);
                if (completed) t.markCompleted();
                tasks.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
