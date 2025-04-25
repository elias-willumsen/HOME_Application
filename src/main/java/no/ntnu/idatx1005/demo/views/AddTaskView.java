package no.ntnu.idatx1005.demo.views;

import javafx.collections.FXCollections;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import no.ntnu.idatx1005.demo.dao.TaskDAO;
import no.ntnu.idatx1005.demo.dao.UserDAO;
import no.ntnu.idatx1005.demo.data.DataProvider;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.data.TaskDistributor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;

/**
 * The AddTaskView class represents the add task screen of the application.
 * This class is responsible for creating the UI elements for adding a task.
 */
public class AddTaskView {

    private final ViewManager viewManager;
    private TextField nameField;
    private TextField estimateField;
    private TextArea descriptionField;
    private DatePicker datePicker;
    private CheckBox recurrableCheckBox;
    private TextField recurrenceIntervalField;
    private Spinner<Integer> difficultySpinner;

    /**
     * Constructor for the AddTaskView class.
     *
     * @param viewManager The view manager to use.
     */
    public AddTaskView(ViewManager viewManager) {
        this.viewManager = viewManager;
    }

    /**
     * Create the add task view.
     *
     * @return The VBox containing the add task view.
     */
    public VBox createAddTaskView() {
        VBox root = new VBox(10);
        root.getStyleClass().add("edit-task-root");

        Label titleLabel = new Label("Add Task");
        titleLabel.getStyleClass().add("edit-task-title");

        nameField = new TextField();
        nameField.setPromptText("Task Name");
        nameField.getStyleClass().add("input-field");

        descriptionField = new TextArea();
        descriptionField.setPromptText("Task Description");
        descriptionField.getStyleClass().add("input-field");

        datePicker = new DatePicker();
        datePicker.setValue(LocalDate.now());
        datePicker.getStyleClass().add("input-field");


        difficultySpinner = new Spinner<>(1, 5, 1);
        difficultySpinner.getStyleClass().add(Spinner.STYLE_CLASS_SPLIT_ARROWS_HORIZONTAL);


        estimateField = new TextField();
        estimateField.setPromptText("Estimated Time (minutes)");
        estimateField.getStyleClass().add("input-field");

        recurrableCheckBox = new CheckBox("Recurrable");
        recurrableCheckBox.setSelected(false);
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
        form.add(new Label("Difficulty:"), 0, 3);
        form.add(difficultySpinner, 1, 3);
        form.add(new Label("Estimated Time:"), 0, 4);
        form.add(estimateField, 1, 4);
        form.add(new Label("Reoccurring:"), 0, 5);
        form.add(recurrableCheckBox, 1, 5);
        form.add(new Label("Interval:"), 0, 6);
        form.add(recurrenceIntervalField, 1, 6);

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
        String name = nameField.getText();
        String description = descriptionField.getText();
        LocalDate date = datePicker.getValue();
        int diffeculty  = difficultySpinner.getValue();
        int estimateTime = Integer.parseInt(estimateField.getText());
        boolean isRecurring = recurrableCheckBox.isSelected();
        int recurrenceInterval = isRecurring ? Integer.parseInt(recurrenceIntervalField.getText()) : 0;

        UserDAO userDAO = new UserDAO();
        TaskDAO taskDAO = new TaskDAO();
        Task newTask = new Task(
                taskDAO.getTasks().size() + 1, // Generate a new ID
                name,
                description,
                false,
                diffeculty,
                estimateTime,
                Date.from(date.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant()),
                isRecurring,
                recurrenceInterval,
                null
                //userDAO.getUserByUsername("oleander") //Fix this.
        );
        new TaskDistributor().delegateSpesificTask(newTask);
        taskDAO.addTask(newTask);
        viewManager.setView(Route.MANAGE_TASK);
    }
}