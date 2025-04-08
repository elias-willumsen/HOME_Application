package no.ntnu.idatx1005.demo.views.elements;

import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import no.ntnu.idatx1005.demo.dao.TaskDAO;
import no.ntnu.idatx1005.demo.dao.UserDAO;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.data.User;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * The TaskElement class represents the task element of the application.
 * This class is responsible for creating the UI elements for tasks.
 */
public class TaskElement extends VBox {
    private final ProgressBar globalProgressBar;
    private final List<Task> tasks;
    private final ScrollPane scrollPane;
    private final TaskDAO taskDAO = new TaskDAO();
    private final UserDAO userDAO = new UserDAO();
    private final User currentUser;

    /**
     * Constructor for the TaskElement class.
     *
     * @param tasks      The list of tasks to display.
     * @param currentUser The current user.
     */
    public TaskElement(List<Task> tasks, int currentUser) {
        this.tasks = tasks;
        this.currentUser = userDAO.publicGetUserById(currentUser);

        globalProgressBar = new ProgressBar(0);
        globalProgressBar.setPrefWidth(300);
        updateGlobalProgressBar();

        VBox taskList = new VBox(10);
        taskList.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(taskList, Priority.ALWAYS);
        taskList.getStyleClass().add("task-element");

        Label globalProgressLabel = new Label("Overall Progress");
        HBox globalProgressBox = new HBox(10, globalProgressLabel, globalProgressBar);
        taskList.getChildren().add(globalProgressBox);

        Map<User, List<Task>> tasksByUser = tasks.stream().collect(Collectors.groupingBy(Task::getTaskUser));

        for (Map.Entry<User, List<Task>> entry : tasksByUser.entrySet()) {
            String userName = entry.getKey().getUsername();
            if(userName != null){
                List<Task> userTasks = entry.getValue();

                ProgressBar userProgressBar = new ProgressBar(0);
                userProgressBar.setPrefWidth(200);
                updateUserProgressBar(userProgressBar, userTasks);

                Label userNameLabel = new Label(userName);
                userNameLabel.getStyleClass().add("task-header");
                HBox header = new HBox(10, userNameLabel, userProgressBar);
                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);
                header.getChildren().add(spacer);

                VBox userTaskList = new VBox(10);
                for (Task task : userTasks) {
                    HBox taskItem = new HBox(10);
                    taskItem.getStyleClass().add("task-item");

                    VBox leftBox = new VBox(2);
                    Label taskNameLabel = new Label(task.getTaskName());
                    taskNameLabel.getStyleClass().add("task-name");

                    Label taskDescriptionLabel = new Label(task.getTaskDescription());
                    taskDescriptionLabel.getStyleClass().add("task-description");
                    leftBox.getChildren().addAll(taskNameLabel, taskDescriptionLabel);

                    HBox rightBox = new HBox(10);
                    rightBox.setPrefWidth(300);
                    Label dueDateLabel = new Label(new SimpleDateFormat("dd-MM HH:mm").format(task.getDueDate()));
                    dueDateLabel.getStyleClass().add("task-due-date");

                    Label countdownLabel = new Label(getCountdown(task.getDueDate()));
                    countdownLabel.getStyleClass().add("task-countdown");

                    CheckBox doneCheckBox = new CheckBox("");
                    doneCheckBox.setSelected(task.getTaskStatus());
                    doneCheckBox.getStyleClass().add("task-checkbox");
                    doneCheckBox.setDisable(!task.getTaskUser().equals(this.currentUser));
                    doneCheckBox.setOnAction(event -> {
                        task.setTaskStatus(doneCheckBox.isSelected());
                        taskDAO.changeTaskStatus(task);
                        updateGlobalProgressBar();
                        updateUserProgressBar(userProgressBar, userTasks);
                    });
                    rightBox.getChildren().addAll(dueDateLabel, countdownLabel, doneCheckBox);

                    Region taskSpacer = new Region();
                    HBox.setHgrow(taskSpacer, Priority.ALWAYS);

                    taskItem.getChildren().addAll(leftBox, taskSpacer, rightBox);
                    userTaskList.getChildren().add(taskItem);
                }
           

                TitledPane userTitledPane = new TitledPane(null, userTaskList);
                userTitledPane.setGraphic(header);
                userTitledPane.setExpanded(false);
                userTitledPane.setMaxWidth(Double.MAX_VALUE);
                userTitledPane.setCollapsible(true);

                taskList.getChildren().add(userTitledPane);
            }
        }

        scrollPane = new ScrollPane(taskList);
        scrollPane.getStyleClass().add("scroll-pane");
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setPrefHeight(600);

        getChildren().add(scrollPane);
        setSpacing(10);
    }

    /**
     * Updates the progress bars.
     */
    private void updateGlobalProgressBar() {
        long completedTasks = tasks.stream().filter(Task::getTaskStatus).count();
        globalProgressBar.setProgress((double) completedTasks / tasks.size());
    }

    /**
     * Updates the user progress bar.
     *
     * @param progressBar The progress bar to update.
     * @param userTasks   The list of tasks for the user.
     */
    private void updateUserProgressBar(ProgressBar progressBar, List<Task> userTasks) {
        long completedTasks = userTasks.stream().filter(Task::getTaskStatus).count();
        progressBar.setProgress((double) completedTasks / userTasks.size());
    }

    /**
     * Get the countdown to the due date.
     *
     * @param dueDate The due date.
     * @return The countdown to the due date.
     */
    private String getCountdown(Date dueDate) {
        java.util.Date utilDate;
        if (dueDate instanceof java.sql.Date) {
            utilDate = new java.util.Date(dueDate.getTime());
        } else {
            utilDate = dueDate;
        }

        LocalDateTime localDateTimeDueDate = utilDate.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();

        Duration duration = Duration.between(LocalDateTime.now(), localDateTimeDueDate);
        long days = duration.toDays();
        long hours = duration.toHours() % 24;
        long minutes = duration.toMinutes() % 60;

        if (duration.isNegative()) {
            return "Overdue";
        } else if (days > 0) {
            return days + " days";
        } else if (hours > 0) {
            return hours + " hours";
        } else {
            return minutes + " minutes";
        }
    }
}