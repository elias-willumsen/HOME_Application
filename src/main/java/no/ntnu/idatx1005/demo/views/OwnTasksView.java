package no.ntnu.idatx1005.demo.views;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import no.ntnu.idatx1005.demo.dao.TaskDAO;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.data.TaskSwapRequest;
import no.ntnu.idatx1005.demo.data.User;

import java.util.List;
import java.util.stream.Collectors;

public class OwnTasksView {

    private final ViewManager viewManager;
    private final User currentUser;
    private List<Task> tasks;
    private List<TaskSwapRequest> pendingRequests;

    public OwnTasksView(ViewManager viewManager, User currentUser) {
        this.viewManager = viewManager;
        this.currentUser = currentUser;
        loadTasks();
        loadPendingRequests();
    }

    private void loadTasks() {
        TaskDAO taskDAO = new TaskDAO();
        this.tasks = taskDAO.getTasksByUser(currentUser);
    }

    private void loadPendingRequests() {
        TaskDAO taskDAO = new TaskDAO();
        this.pendingRequests = taskDAO.getPendingRequestsForUser(currentUser);
    }

    public VBox createOwnTasksView() {
        VBox root = new VBox(10);
        root.getStyleClass().add("own-tasks-root");

        Label titleLabel = new Label("My Tasks");
        titleLabel.getStyleClass().add("own-tasks-title");

        VBox taskList = new VBox(10);
        taskList.getStyleClass().add("task-list");

        for (Task task : tasks) {
            HBox taskItem = new HBox(10);
            taskItem.getStyleClass().add("task-item");

            Label taskNameLabel = new Label(task.getTaskName());
            taskNameLabel.getStyleClass().add("task-name");

            Label taskDescriptionLabel = new Label(task.getTaskDescription());
            taskDescriptionLabel.getStyleClass().add("task-description");

            Button swapButton = new Button("Request Swap");
            swapButton.getStyleClass().add("swap-button");
            swapButton.setOnAction(event -> requestTaskSwap(task));

            taskItem.getChildren().addAll(taskNameLabel, taskDescriptionLabel, swapButton);
            taskList.getChildren().add(taskItem);
        }

        VBox pendingRequestList = new VBox(10);
        pendingRequestList.getStyleClass().add("pending-request-list");

        Label pendingRequestsLabel = new Label("Pending Task Swap Requests");
        pendingRequestsLabel.getStyleClass().add("pending-requests-title");

        for (TaskSwapRequest request : pendingRequests) {
            HBox requestItem = new HBox(10);
            requestItem.getStyleClass().add("request-item");

            Label requestLabel = new Label("Task: " + request.getTask().getTaskName() + " from " + request.getRequester().getUsername());
            requestLabel.getStyleClass().add("request-label");

            Button acceptButton = new Button("Accept");
            acceptButton.getStyleClass().add("accept-button");
            acceptButton.setOnAction(event -> acceptTaskSwap(request));

            Button rejectButton = new Button("Reject");
            rejectButton.getStyleClass().add("reject-button");
            rejectButton.setOnAction(event -> rejectTaskSwap(request));

            requestItem.getChildren().addAll(requestLabel, acceptButton, rejectButton);
            pendingRequestList.getChildren().add(requestItem);
        }

        root.getChildren().addAll(titleLabel, taskList, pendingRequestsLabel, pendingRequestList);

        return root;
    }

    private void requestTaskSwap(Task task) {
        // Implement task swap request logic
        TaskDAO taskDAO = new TaskDAO();
        taskDAO.requestTaskSwap(currentUser, task);
        loadPendingRequests();
    }

    private void acceptTaskSwap(TaskSwapRequest request) {
        // Implement task swap acceptance logic
        TaskDAO taskDAO = new TaskDAO();
        taskDAO.acceptTaskSwap(request);
        loadTasks();
        loadPendingRequests();
    }

    private void rejectTaskSwap(TaskSwapRequest request) {
        // Implement task swap rejection logic
        TaskDAO taskDAO = new TaskDAO();
        taskDAO.rejectTaskSwap(request);
        loadPendingRequests();
    }
}