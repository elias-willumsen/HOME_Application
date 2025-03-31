package no.ntnu.idatx1005.demo.views.elements;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import no.ntnu.idatx1005.demo.dao.TaskDAO;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.views.Route;
import no.ntnu.idatx1005.demo.views.ViewManager;

import java.text.SimpleDateFormat;

public class EditTaskElement extends HBox {
    private final Task task;
    private final ViewManager viewManager;

    /**
     * Constructor for the EditTaskElement class.
     *
     * @param task The task to display.
     * @param viewManager The view manager to use.
     */
    public EditTaskElement(Task task, ViewManager viewManager) {
        this.task = task;
        this.viewManager = viewManager;

        Label taskNameLabel = new Label(task.getTaskName());
        taskNameLabel.getStyleClass().add("task-name");

        Label taskDescriptionLabel = new Label(task.getTaskDescription());
        taskDescriptionLabel.getStyleClass().add("task-description");

        Label taskDifficultyLabel = new Label("Difficulty: " + task.getTaskDifficulty());
        taskDifficultyLabel.getStyleClass().add("task-difficulty");

        VBox textWrapper = new VBox(3);
        textWrapper.getChildren().addAll(taskNameLabel, taskDescriptionLabel, taskDifficultyLabel);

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
                spacer,
                taskDueDateLabel,
                editButton,
                removeButton
        );

        setSpacing(10);
        setAlignment(Pos.CENTER_LEFT);

        // CSS Class for background / frame
        getStyleClass().add("task-element-row");
    }

    /**
     * Open the edit task view.
     */
    private void openEditTaskView() {
        viewManager.setCurrentTask(task);
        viewManager.setView(Route.EDIT_TASK);
    }

    /**
     * Remove the task from the data source.
     */
    private void removeTask() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Task");
        alert.setHeaderText("Are you sure you want to delete this task?");
        alert.setContentText("Task: " + task.getTaskName());

        ButtonType buttonTypeYes = new ButtonType("Yes");
        ButtonType buttonTypeNo = new ButtonType("No", ButtonBar.ButtonData.CANCEL_CLOSE);

        alert.getButtonTypes().setAll(buttonTypeYes, buttonTypeNo);

        alert.showAndWait().ifPresent(response -> {
            if (response == buttonTypeYes) {
                // Remove the task from the data source
                TaskDAO taskDAO = new TaskDAO();
                taskDAO.deleteTask(task);

                // Update the view
                viewManager.setView(Route.MANAGE_TASK);
            }
        });
    }
}