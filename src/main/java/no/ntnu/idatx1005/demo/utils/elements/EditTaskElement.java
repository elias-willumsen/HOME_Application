package no.ntnu.idatx1005.demo.utils.elements;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.utils.Route;
import no.ntnu.idatx1005.demo.utils.ViewManager;

import java.text.SimpleDateFormat;

public class EditTaskElement extends HBox {
    private final Task task;
    private final ViewManager viewManager;

    public EditTaskElement(Task task, ViewManager viewManager) {
        this.task = task;
        this.viewManager = viewManager;

        Label taskNameLabel = new Label(task.getTaskName());
        taskNameLabel.getStyleClass().add("task-name");

        Label taskDescriptionLabel = new Label(task.getTaskDescription());
        taskDescriptionLabel.getStyleClass().add("task-description");

        Label taskDueDateLabel = new Label(new SimpleDateFormat("dd-MM HH:mm").format(task.getDueDate()));
        taskDueDateLabel.getStyleClass().add("task-due-date");

        Button editButton = new Button("Edit");
        editButton.getStyleClass().add("edit-button");

        Button removeButton = new Button("Remove");
        removeButton.getStyleClass().add("remove-button");

        editButton.setOnAction(event -> openEditTaskView());
        removeButton.setOnAction(event -> removeTask());

        getChildren().addAll(taskNameLabel, taskDescriptionLabel, taskDueDateLabel, editButton, removeButton);
        setSpacing(10);
    }

    private void openEditTaskView() {
        viewManager.setCurrentTask(task);
        viewManager.setView(Route.EDIT_TASK);
    }

    private void removeTask() {
        // Implement the logic to remove the task from the data source
        // For example, you can call a method in the viewManager to handle this
        //viewManager.removeTask(task);
    }
}