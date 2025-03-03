package no.ntnu.idatx1005.demo.utils;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.data.User;
import no.ntnu.idatx1005.demo.utils.elements.TaskElement;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * The TasksView class represents the tasks screen of the application.
 */
public class TasksView {

    private final ViewManager viewManager;

    /**
     * Constructor for TasksView.
     *
     * @param viewManager The ViewManager handling scene transitions.
     */
    public TasksView(ViewManager viewManager) {
        this.viewManager = viewManager;
    }

    /**
     * Creates the tasks view layout.
     *
     * @return A VBox containing the tasks screen UI.
     */
    public VBox createTasksView() {
        VBox root = new VBox(10);
        root.getStyleClass().add("home-root");

        // Create dummy data
        User user = new User(1, "John Doe", "john.doe@example.com", new byte[0]);
        List<Task> tasks = Arrays.asList(
                new Task(1, "Task 1", "Description 1", false, 3, 60, new Date(), false, 0, user),
                new Task(2, "Task 2", "Description 2", true, 2, 30, new Date(), false, 0, user),
                new Task(3, "Task 3", "Description 3", false, 1, 15, new Date(), false, 0,user)
        );

        // Create TaskElement
        TaskElement taskElement = new TaskElement(user.getUsername(), tasks);

        // Add TaskElement to the root
        root.getChildren().add(taskElement);

        return root;
    }
}