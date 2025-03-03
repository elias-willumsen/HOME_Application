package no.ntnu.idatx1005.demo.utils;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/**
 * The AddTaskView class represents the add task screen of the application.
 */
public class EditTaskView {

    private final ViewManager viewManager;

    /**
     * Constructor for AddTaskView.
     *
     * @param viewManager The ViewManager handling scene transitions.
     */
    public EditTaskView(ViewManager viewManager) {
        this.viewManager = viewManager;
    }

    /**
     * Creates the add task view layout.
     *
     * @return A VBox containing the add task screen UI.
     */
    public VBox createEditTaskView() {
        VBox root = new VBox(10);
        root.getStyleClass().add("add-task-root");

        Label titleLabel = new Label("Edit Task");
        titleLabel.getStyleClass().add("add-task-title");

        TextField taskNameField = new TextField();
        taskNameField.setPromptText("Task Name");

        Button addButton = new Button("Add");
        addButton.setOnAction(event -> {
            // Add task logic here
            viewManager.setView(Route.HOME);
        });
        addButton.getStyleClass().add("button");

        Button backButton = new Button("Back");
        backButton.setOnAction(event -> viewManager.setView(Route.HOME));
        backButton.getStyleClass().add("button");

        root.getChildren().addAll(titleLabel, taskNameField, addButton, backButton);

        return root;
    }
}