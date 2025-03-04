package no.ntnu.idatx1005.demo.utils;

import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import no.ntnu.idatx1005.demo.data.DataProvider;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.utils.elements.TaskElement;

import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.List;
import java.util.Locale;

/**
 * The TasksView class represents the tasks view of the application.
 * This class is responsible for creating the UI elements for displaying tasks.
 */
public class TasksView {

    private final ViewManager viewManager;
    private int currentWeek;

    /**
     * Constructor for the TasksView class.
     *
     * @param viewManager The view manager to use.
     */
    public TasksView(ViewManager viewManager) {
        this.viewManager = viewManager;
        this.currentWeek = getCurrentWeek();
    }

    /**
     * Creates the tasks view layout.
     *
     * @return A new VBox containing the tasks view layout.
     */
    public VBox createTasksView() {
        VBox root = new VBox(10);
        root.getStyleClass().add("task-view-root");

        HBox header = new HBox(10);
        Button prevButton = new Button("Previous");
        prevButton.getStyleClass().add("button prev-button");
        Button nextButton = new Button("Next");
        nextButton.getStyleClass().add("button next-button");
        Label weekLabel = new Label("Week " + currentWeek);
        weekLabel.getStyleClass().add("week-label");

        prevButton.setOnAction(event -> {
            currentWeek--;
            weekLabel.setText("Week " + currentWeek);
            updateTasks(root);
        });

        nextButton.setOnAction(event -> {
            currentWeek++;
            weekLabel.setText("Week " + currentWeek);
            updateTasks(root);
        });

        header.getChildren().addAll(prevButton, weekLabel, nextButton);
        header.setSpacing(40);

        root.getChildren().add(header);

        updateTasks(root);

        return root;
    }

    /**
     * Updates the tasks displayed in the view.
     *
     * @param root The root element of the view.
     */
    private void updateTasks(VBox root) {
        List<Task> tasks = DataProvider.getTasksForWeek(currentWeek);
        TaskElement taskElement = new TaskElement(tasks);
        if (root.getChildren().size() > 1) {
            root.getChildren().set(1, taskElement);
        } else {
            root.getChildren().add(taskElement);
        }
    }

    /**
     * Gets the current week number.
     *
     * @return The current week number.
     */
    private int getCurrentWeek() {
        LocalDate now = LocalDate.now();
        WeekFields weekFields = WeekFields.of(Locale.getDefault());
        return now.get(weekFields.weekOfWeekBasedYear());
    }
}