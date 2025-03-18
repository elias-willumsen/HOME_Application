package no.ntnu.idatx1005.demo.views.elements;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.views.Route;
import no.ntnu.idatx1005.demo.views.ViewManager;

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

        VBox textWrapper = new VBox(3);
        textWrapper.getChildren().addAll(taskNameLabel, taskDescriptionLabel);

        Label taskDueDateLabel = new Label(new SimpleDateFormat("dd-MM HH:mm").format(task.getDueDate()));
        taskDueDateLabel.getStyleClass().add("task-due-date");

        Button editButton = new Button("Edit");
        editButton.getStyleClass().add("edit-button");

        Button removeButton = new Button("Remove");
        removeButton.getStyleClass().add("remove-button");

        editButton.setOnAction(event -> openEditTaskView());
        removeButton.setOnAction(event -> removeTask());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        getChildren().addAll(
            textWrapper,
            taskDueDateLabel,
            spacer,
            editButton,
            removeButton
        );

        setSpacing(10);
        setAlignment(Pos.CENTER_LEFT);

        // CSS Class for background / frame
        getStyleClass().add("task-element-row");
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