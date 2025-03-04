package no.ntnu.idatx1005.demo.utils;

import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.data.User;
import no.ntnu.idatx1005.demo.utils.elements.TaskElement;

import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * The TasksView class represents the tasks screen of the application.
 */
public class TasksView {

    private final ViewManager viewManager;
    private int currentWeek;

    /**
     * Constructor for TasksView.
     *
     * @param viewManager The ViewManager handling scene transitions.
     */
    public TasksView(ViewManager viewManager) {
        this.viewManager = viewManager;
        this.currentWeek = getCurrentWeek();
    }

    /**
     * Creates the tasks view layout.
     *
     * @return A VBox containing the tasks screen UI.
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
            // TODO: Implement getting previous week tasks
            currentWeek--;
            weekLabel.setText("Week " + currentWeek);
        });

        nextButton.setOnAction(event -> {
            // TODO: Implement getting next week tasks
            currentWeek++;
            weekLabel.setText("Week " + currentWeek);
        });

        header.getChildren().addAll(prevButton, weekLabel, nextButton);
        header.setSpacing(40);

        root.getChildren().add(header);

        // Create dummy data
        User user = new User(1, "John Doe", "john.doe@example.com", new byte[0]);
        List<Task> tasks = Arrays.asList(
                new Task(1, "Task 1", "Description 1", false, 3, 60, new Date(), false, 0, user),
                new Task(2, "Task 2", "Description 2", true, 2, 30, new Date(), false, 0, user),
                new Task(3, "Task 3", "Description 3", false, 1, 15, new Date(), false, 0,user)
        );

        // TODO: Implement getting tasks for the current week

        // Create TaskElement
        TaskElement taskElement = new TaskElement(user.getUsername(), tasks);

        // Add TaskElement to the root
        root.getChildren().add(taskElement);

        return root;
    }


    private int getCurrentWeek() {
        LocalDate now = LocalDate.now();
        WeekFields weekFields = WeekFields.of(Locale.getDefault());
        return now.get(weekFields.weekOfWeekBasedYear());
    }
}