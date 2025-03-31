package no.ntnu.idatx1005.demo.views;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import no.ntnu.idatx1005.demo.dao.TaskDAO;
import no.ntnu.idatx1005.demo.data.DataProvider;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.views.elements.EditTaskElement;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * The ManageTaskView class represents the manage task view of the application.
 * This class is responsible for creating the UI elements for managing tasks.
 */
public class ManageTaskView {

    private final ViewManager viewManager;
    private List<Task> tasks;
    private VBox taskList;
    private final TaskDAO taskDAO;

    /**
     * Constructor for the ManageTaskView class.
     *
     * @param viewManager The view manager to use.
     */
    public ManageTaskView(ViewManager viewManager) {
        this.viewManager = viewManager;
        this.taskDAO = new TaskDAO();
        setTasks();
    }

    /**
     * Creates the manage task view layout.
     *
     * @return A new VBox containing the manage task view layout.
     */
    public VBox createManageTaskView() {
        VBox root = new VBox(10);
        root.getStyleClass().add("manage-task-root");

        Label titleLabel = new Label("Manage Tasks");
        titleLabel.getStyleClass().add("manage-task-title");

        Button addTaskButton = new Button("Add Task");
        addTaskButton.setOnAction(event -> viewManager.setView(Route.ADD_TASK));
        addTaskButton.getStyleClass().add("button");

        ComboBox<String> sortDropdown = new ComboBox<>();
        sortDropdown.getItems().addAll("Sort by Name", "Sort by Date", "Sort by Status");
        sortDropdown.setValue("Sort by Name");
        sortDropdown.setOnAction(event -> sortTasks(sortDropdown.getValue()));
        sortDropdown.getStyleClass().add("sort-dropdown");

        ComboBox<String> filterDropdown = new ComboBox<>();
        filterDropdown.getItems().addAll("All Tasks", "Overdue Tasks", "Tasks Last Week", "Tasks This Week", "Recurring Tasks", "Non-Recurring Tasks");
        filterDropdown.setValue("All Tasks");
        filterDropdown.setOnAction(event -> filterTasks(filterDropdown.getValue()));
        filterDropdown.getStyleClass().add("filter-dropdown");

        HBox header = new HBox(10, addTaskButton, sortDropdown, filterDropdown);
        header.getStyleClass().add("manage-task-header");
        HBox.setHgrow(sortDropdown, Priority.ALWAYS);
        HBox.setHgrow(filterDropdown, Priority.ALWAYS);

        taskList = new VBox(10);
        updateTaskList();

        ScrollPane scrollPane = new ScrollPane(taskList);
        scrollPane.setFitToWidth(true);
        scrollPane.getStyleClass().add("manage-task-scroll");

        root.getChildren().addAll(titleLabel, header, scrollPane);

        return root;
    }

    /**
     * Sets the tasks list.
     */
    private void setTasks() {
        this.tasks = taskDAO.getTasks();
    }

    /**
     * Updates the task list.
     */
    private void updateTaskList() {
        taskList.getChildren().clear();
        for (Task task : tasks) {
            EditTaskElement taskElement = new EditTaskElement(task, viewManager);
            taskList.getChildren().add(taskElement);
        }
    }

    /**
     * Sorts the tasks based on the given criteria.
     *
     * @param criteria The sorting criteria.
     */
    private void sortTasks(String criteria) {
        switch (criteria) {
            case "Sort by Name":
                tasks = tasks.stream()
                        .sorted(Comparator.comparing(Task::getTaskName))
                        .collect(Collectors.toList());
                break;
            case "Sort by Date":
                tasks = tasks.stream()
                        .sorted(Comparator.comparing(Task::getDueDate))
                        .collect(Collectors.toList());
                break;
            case "Sort by Status":
                tasks = tasks.stream()
                        .sorted(Comparator.comparing(Task::getTaskStatus))
                        .collect(Collectors.toList());
                break;
            default:
                break;
        }
        updateTaskList();
    }

    /**
     * Filters the tasks based on the given filter.
     *
     * @param filter The filter to apply.
     */
    private void filterTasks(String filter) {
        switch (filter) {
            case "Overdue Tasks":
                tasks = taskDAO.getTasks().stream()
                        .filter(task -> task.getDueDate().before(new Date()) && !task.getTaskStatus())
                        .collect(Collectors.toList());
                break;
            case "Tasks Last Week":
                tasks = taskDAO.getTasks().stream()
                        .filter(task -> {
                            LocalDate now = LocalDate.now();
                            LocalDate dueDate = ((java.sql.Date) task.getDueDate()).toLocalDate();
                            return dueDate.isAfter(now.minusDays(7)) && dueDate.isBefore(now);
                        })
                        .collect(Collectors.toList());
                break;
            case "Tasks This Week":
                tasks = taskDAO.getTasks().stream()
                        .filter(task -> {
                            LocalDate now = LocalDate.now();
                            LocalDate dueDate = ((java.sql.Date) task.getDueDate()).toLocalDate();
                            return dueDate.isAfter(now.minusDays(now.getDayOfWeek().getValue())) &&
                                    dueDate.isBefore(now.plusDays(7 - now.getDayOfWeek().getValue()));
                        })
                        .collect(Collectors.toList());
                break;
            case "Recurring Tasks":
                tasks = taskDAO.getTasks().stream()
                        .filter(Task::getIsRecurring)
                        .collect(Collectors.toList());
                break;
            case "Non-Recurring Tasks":
                tasks = taskDAO.getTasks().stream()
                        .filter(task -> !task.getIsRecurring())
                        .collect(Collectors.toList());
                break;
            default:
                tasks = taskDAO.getTasks();
                break;
        }
        updateTaskList();
    }
}