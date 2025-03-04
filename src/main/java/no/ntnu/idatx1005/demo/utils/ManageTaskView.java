package no.ntnu.idatx1005.demo.utils;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.data.User;
import no.ntnu.idatx1005.demo.utils.elements.EditTaskElement;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

public class ManageTaskView {

    private final ViewManager viewManager;
    private List<Task> tasks;
    private VBox taskList;

    public ManageTaskView(ViewManager viewManager) {
        this.viewManager = viewManager;
        setTasks();
    }

    public VBox createManageTaskView() {
        VBox root = new VBox(10);
        root.getStyleClass().add("manage-task-root");

        Label titleLabel = new Label("Manage Tasks");
        titleLabel.getStyleClass().add("manage-task-title");

        Button addTaskButton = new Button("Add Task");
        addTaskButton.setOnAction(event -> viewManager.setView(Route.ADD_TASK));
        addTaskButton.getStyleClass().add("button");

        ComboBox<String> sortDropdown = new ComboBox<>();
        sortDropdown.getItems().addAll("Sort by Name", "Sort by Date", "Sort by Status");
        sortDropdown.setValue("Sort by Name");
        sortDropdown.setOnAction(event -> sortTasks(sortDropdown.getValue()));

        HBox header = new HBox(10, addTaskButton, sortDropdown);
        HBox.setHgrow(sortDropdown, Priority.ALWAYS);

        taskList = new VBox(10);
        updateTaskList();

        ScrollPane scrollPane = new ScrollPane(taskList);
        scrollPane.setFitToWidth(true);

        root.getChildren().addAll(titleLabel, header, scrollPane);

        return root;
    }

    private void setTasks() {
        User user = new User(1, "John Doe", "john.doe@example.com", new byte[0]);
        this.tasks = Arrays.asList(
                new Task(1, "Task 1", "Description 1", false, 3, 60, new Date(), false, 0, user),
                new Task(2, "Task 2", "Description 2", true, 2, 30, new Date(), false, 0, user),
                new Task(3, "Task 3", "Description 3", false, 1, 15, new Date(), false, 0, user)
        );
    }

    private void updateTaskList() {
        taskList.getChildren().clear();
        for (Task task : tasks) {
            EditTaskElement taskElement = new EditTaskElement(task, viewManager);
            taskList.getChildren().add(taskElement);
        }
    }

    private void sortTasks(String criteria) {
        switch (criteria) {
            case "Sort by Name":
                tasks = tasks.stream()
                        .sorted(Comparator.comparing(Task::getTaskName))
                        .toList();
                break;
            case "Sort by Date":
                tasks = tasks.stream()
                        .sorted(Comparator.comparing(Task::getDueDate))
                        .toList();
                break;
            case "Sort by Status":
                tasks = tasks.stream()
                        .sorted(Comparator.comparing(Task::getTaskStatus))
                        .toList();
                break;
            default:
                break;
        }
        updateTaskList();
    }
}