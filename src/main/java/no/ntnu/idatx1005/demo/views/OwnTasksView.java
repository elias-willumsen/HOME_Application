package no.ntnu.idatx1005.demo.views;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Popup;
import javafx.util.Duration;
import no.ntnu.idatx1005.demo.dao.TaskDAO;
import no.ntnu.idatx1005.demo.dao.TaskSwapDAO;
import no.ntnu.idatx1005.demo.dao.UserDAO;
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
    private List<TaskSwapRequest> sentRequests;
    private final TaskDAO taskDAO;
    private final UserDAO userDAO;
    private final List<User> allUsers;
    private Label pendingRequestStatusLabel;
    private VBox sentRequestList;
    private final TaskSwapDAO taskSwapDAO;

    /**
     * Constructor for the OwnTasksView class.
     *
     * @param viewManager The view manager to use.
     * @param currentUserID The ID of the current user.
     */
    public OwnTasksView(ViewManager viewManager, int currentUserID) {
        this.viewManager = viewManager;
        this.taskDAO = new TaskDAO();
        this.userDAO = new UserDAO();
        this.currentUser = userDAO.publicGetUserById(currentUserID);
        this.allUsers = userDAO.getUsers();
        this.taskSwapDAO = new TaskSwapDAO();
        loadTasks();
        loadPendingRequests();
        loadSentRequests();
    }

    private void loadTasks() {
        this.tasks = taskDAO.getTasksForUser(currentUser)
                .stream()
                .filter(task -> !task.getTaskStatus()).toList();
    }

    private void loadPendingRequests() {
        this.pendingRequests = taskSwapDAO.getPendingRequestsForUser(currentUser);
    }

    private void loadSentRequests() {
        this.sentRequests = taskSwapDAO.getSentRequestsByUser(currentUser);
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

            VBox taskDetails = new VBox(5);
            taskDetails.getStyleClass().add("task-details");

            Label taskNameLabel = new Label(task.getTaskName());
            taskNameLabel.getStyleClass().add("task-name");

            Label taskDescriptionLabel = new Label(task.getTaskDescription());
            taskDescriptionLabel.getStyleClass().add("task-description");

            taskDetails.getChildren().addAll(taskNameLabel, taskDescriptionLabel);

            ComboBox<User> userComboBox = new ComboBox<>();
            userComboBox.getItems().addAll(allUsers.stream().filter(user -> !user.equals(currentUser)).collect(Collectors.toList()));
            userComboBox.setPromptText("Select user");

            userComboBox.setCellFactory(param -> new ListCell<User>() {
                @Override
                protected void updateItem(User user, boolean empty) {
                    super.updateItem(user, empty);
                    if (empty || user == null) {
                        setText(null);
                    } else {
                        setText(user.getUsername());
                    }
                }
            });

            userComboBox.setButtonCell(new ListCell<User>() {
                @Override
                protected void updateItem(User user, boolean empty) {
                    super.updateItem(user, empty);
                    if (empty || user == null) {
                        setText("Select user");
                    } else {
                        setText(user.getUsername());
                    }
                }
            });

            Button swapButton = new Button("Request Swap");
            swapButton.getStyleClass().add("swap-button");
            swapButton.setOnAction(event -> {
                User selectedUser = userComboBox.getValue();
                if (selectedUser != null) {
                    requestTaskSwap(task, selectedUser);
                } else {
                    // Handle case where no user is selected
                    Alert alert = new Alert(Alert.AlertType.WARNING, "Please select a user to swap with.");
                    alert.showAndWait();
                }
            });

            taskItem.getChildren().addAll(taskDetails, userComboBox, swapButton);
            taskList.getChildren().add(taskItem);
        }

        ScrollPane taskScrollPane = new ScrollPane(taskList);
        taskScrollPane.setFitToWidth(true);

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

        ScrollPane pendingRequestScrollPane = new ScrollPane(pendingRequestList);
        pendingRequestScrollPane.setFitToWidth(true);

        sentRequestList = new VBox(10);
        sentRequestList.getStyleClass().add("sent-request-list");

        Label sentRequestsLabel = new Label("Sent Task Swap Requests");
        sentRequestsLabel.getStyleClass().add("sent-requests-title");

        updateSentRequestsView();

        ScrollPane sentRequestScrollPane = new ScrollPane(sentRequestList);
        sentRequestScrollPane.setFitToWidth(true);

        pendingRequestStatusLabel = new Label();
        updatePendingRequestStatus();

        root.getChildren().addAll(titleLabel, taskScrollPane, pendingRequestsLabel, pendingRequestScrollPane, sentRequestsLabel, sentRequestScrollPane, pendingRequestStatusLabel);

        return root;
    }

    public void requestTaskSwap(Task task, User selectedUser) {
        try {
            taskSwapDAO.requestTaskSwap(currentUser, task, selectedUser);

            Platform.runLater(() -> {
                loadPendingRequests();
                loadSentRequests();
                updatePendingRequestStatus();
                updateSentRequestsView();

                showNotification("Task swap request sent to " + selectedUser.getUsername());
            });
        } catch (IllegalStateException e) {
            Platform.runLater(() -> {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Duplicate Request");
                alert.setHeaderText("Request Already Exists");
                alert.setContentText("You have already sent a swap request for this task to this user.");
                alert.showAndWait();
            });
        }
    }

    private void showNotification(String message) {
        Popup popup = new Popup();
        Label label = new Label(message);
        label.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-padding: 10px;");
        popup.getContent().add(label);

        PauseTransition delay = new PauseTransition(Duration.seconds(3));
        delay.setOnFinished(event -> popup.hide());
        delay.play();
    }

    private void acceptTaskSwap(TaskSwapRequest request) {
        taskSwapDAO.acceptTaskSwap(request);

        Platform.runLater(() -> {
            ScaleTransition scaleTransition = new ScaleTransition(Duration.seconds(0.5), pendingRequestStatusLabel);
            scaleTransition.setFromX(1.0);
            scaleTransition.setFromY(1.0);
            scaleTransition.setToX(1.5);
            scaleTransition.setToY(1.5);
            scaleTransition.setAutoReverse(true);
            scaleTransition.setCycleCount(2);

            FadeTransition fadeTransition = new FadeTransition(Duration.seconds(0.5), pendingRequestStatusLabel);
            fadeTransition.setFromValue(1.0);
            fadeTransition.setToValue(0.5);
            fadeTransition.setAutoReverse(true);
            fadeTransition.setCycleCount(2);

            ParallelTransition parallelTransition = new ParallelTransition(scaleTransition, fadeTransition);
            parallelTransition.setOnFinished(event -> {
                loadTasks();
                loadPendingRequests();
                loadSentRequests();
                updatePendingRequestStatus();
                updateSentRequestsView();
            });

            parallelTransition.play();

            //MediaPlayer mediaPlayer = new MediaPlayer(new Media(getClass().getResource("/success-sound.mp3").toExternalForm()));
            //mediaPlayer.play();
        });
    }

    private void rejectTaskSwap(TaskSwapRequest request) {
        taskSwapDAO.rejectTaskSwap(request);
        loadPendingRequests();
        loadSentRequests();
        updatePendingRequestStatus();
        updateSentRequestsView();

    }

    private void updatePendingRequestStatus() {
        if (pendingRequests.isEmpty()) {
            pendingRequestStatusLabel.setText("No pending requests.");
        } else {
            pendingRequestStatusLabel.setText("You have " + pendingRequests.size() + " pending request(s).");
        }
    }

    private void updateSentRequestsView() {
        sentRequestList.getChildren().clear();
        for (TaskSwapRequest request : sentRequests) {
            HBox requestItem = new HBox(10);
            requestItem.getStyleClass().add("request-item");

            Label requestLabel = new Label("Task: " + request.getTask().getTaskName() + " to " + request.getRequestedUser().getUsername());
            requestLabel.getStyleClass().add("request-label");

            requestItem.getChildren().add(requestLabel);
            sentRequestList.getChildren().add(requestItem);
        }
    }
}