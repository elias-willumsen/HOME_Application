package no.ntnu.idatx1005.demo.views;

import javafx.collections.FXCollections;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import no.ntnu.idatx1005.demo.dao.TaskDAO;
import no.ntnu.idatx1005.demo.data.Task;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;

/**
 * The EditTaskView class represents the edit task screen of the application.
 * This class is responsible for creating the UI elements for editing a task.
 */
public class EditTaskView {

    private final ViewManager viewManager;
    private Task task;
    private TextField nameField;
    private TextArea descriptionField;
    private DatePicker datePicker;
    private CheckBox recurrableCheckBox;
    private TextField recurrenceIntervalField;
    private Spinner<Integer> difficultySpinner;

    /**
     * Constructor for the EditTaskView class.
     *
     * @param viewManager The view manager to use.
     */
    public EditTaskView(ViewManager viewManager, Task task) {
        this.viewManager = viewManager;
        this.task = task;
    }

    /**
     * Create the edit task view.
     */
    public VBox createEditTaskView() {
        VBox root = new VBox(10);
        root.getStyleClass().add("edit-task-root");

        Label titleLabel = new Label("Edit Task");
        titleLabel.getStyleClass().add("edit-task-title");

        nameField = new TextField(task.getTaskName());
        nameField.setPromptText("Task Name");
        nameField.getStyleClass().add("input-field");

        descriptionField = new TextArea(task.getTaskDescription());
        descriptionField.setPromptText("Task Description");
        descriptionField.getStyleClass().add("input-field");

        // Handle java.sql.Date to java.util.Date conversion
        Date dueDate = task.getDueDate();
        LocalDate localDueDate;
        if (dueDate instanceof java.sql.Date) {
            localDueDate = new java.util.Date(dueDate.getTime()).toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
        } else {
            localDueDate = dueDate.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
        }

        datePicker = new DatePicker(localDueDate);
        datePicker.getStyleClass().add("input-field");

        recurrableCheckBox = new CheckBox("Recurrable");
        recurrableCheckBox.setSelected(task.getIsRecurring());
        recurrableCheckBox.getStyleClass().add("input-field");
        recurrableCheckBox.setOnAction(event -> toggleRecurrenceInterval());

        recurrenceIntervalField = new TextField();
        recurrenceIntervalField.setPromptText("Recurrence Interval (days)");
        recurrenceIntervalField.getStyleClass().add("input-field");
        recurrenceIntervalField.setDisable(!recurrableCheckBox.isSelected());

        Button saveButton = new Button("Save");
        saveButton.getStyleClass().add("button");
        saveButton.setOnAction(event -> saveTask());

        Button cancelButton = new Button("Cancel");
        cancelButton.getStyleClass().add("button");
        cancelButton.setOnAction(event -> viewManager.setView(Route.MANAGE_TASK));

        difficultySpinner = new Spinner<>(1, 5, task.getTaskDifficulty());
        difficultySpinner.getStyleClass().add("input-field");

        HBox buttons = new HBox(10, saveButton, cancelButton);
        buttons.getStyleClass().add("button-container");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.add(new Label("Name:"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(new Label("Description:"), 0, 1);
        form.add(descriptionField, 1, 1);
        form.add(new Label("Date:"), 0, 2);
        form.add(datePicker, 1, 2);
        form.add(new Label("Reoccurring:"), 0, 4);
        form.add(recurrableCheckBox, 1, 4);
        form.add(new Label("Interval:"), 0, 5);
        form.add(recurrenceIntervalField, 1, 5);
        form.add(new Label("Difficulty:"), 0, 6);
        form.add(difficultySpinner, 1, 6);

        root.getChildren().addAll(titleLabel, form, buttons);

        return root;
    }

    /**
     * toggleRecurrenceInterval method toggles the recurrence interval
     * field based on the recurrable checkbox.
     */
    private void toggleRecurrenceInterval() {
        recurrenceIntervalField.setDisable(!recurrableCheckBox.isSelected());
    }

    /**
     * saveTask method saves the task with the updated information.
     */
    private void saveTask() {
        TaskDAO taskDAO = new TaskDAO();
        task.setTaskName(nameField.getText());
        task.setTaskDescription(descriptionField.getText());
        task.setDueDate(Date.from(datePicker.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        task.setIsRecurring(recurrableCheckBox.isSelected());
        task.setTaskDifficulty(difficultySpinner.getValue());
        if (recurrableCheckBox.isSelected()) {
            String intervalText = recurrenceIntervalField.getText();
            if (!intervalText.isEmpty()) {
                task.setRecurrenceInterval(Integer.parseInt(intervalText));
            } else {
                task.setRecurrenceInterval(0); // or handle as needed
            }
        }
        taskDAO.editTask(task);
        viewManager.setView(Route.MANAGE_TASK);
    }
}