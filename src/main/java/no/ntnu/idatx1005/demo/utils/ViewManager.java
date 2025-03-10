package no.ntnu.idatx1005.demo.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import java.util.logging.Logger;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import no.ntnu.idatx1005.demo.data.Settings;
import no.ntnu.idatx1005.demo.data.Task;

public class ViewManager {
    private static final Logger logger = Logger.getLogger(ViewManager.class.getName());
    private final Stage stage;
    private final Map<Route, Supplier<Parent>> viewSuppliers = new HashMap<>();
    private Parent homeRoot;
    private IndexView indexView;
    private Task currentTask;
    private int currentUserId;

    public ViewManager(Stage stage) {
        this.stage = stage;
        this.indexView = new IndexView(this);
        initializeViews();
    }

    public Task getCurrentTask() {
        return currentTask;
    }

    public void setCurrentTask(Task task) {
        this.currentTask = task;
    }

    private void initializeViews() {
        viewSuppliers.put(Route.LOGIN, () -> new LoginView(this).createLoginView());
        viewSuppliers.put(Route.TASKS, () -> new TasksView(this).createTasksView());
        viewSuppliers.put(Route.HOME, this::getOrCreateIndexView);
        viewSuppliers.put(Route.SETTINGS, () -> new SettingsView(this).createSettingsView());
        viewSuppliers.put(Route.MANAGE_TASK, () -> new ManageTaskView(this).createManageTaskView());
        viewSuppliers.put(Route.EDIT_TASK, () -> new EditTaskView(this, currentTask).createEditTaskView());
        viewSuppliers.put(Route.ADD_TASK, () -> new AddTaskView(this).createAddTaskView());
    }

    public void enableDarkMode() {
        stage.getScene().getStylesheets().add(getClass().getResource("/dark-mode.css").toExternalForm());
    }

    public void disableDarkMode() {
        stage.getScene().getStylesheets().remove(getClass().getResource("/dark-mode.css").toExternalForm());
    }

    public void setFontSize(double size) {
        stage.getScene().getRoot().setStyle("-fx-font-size: " + size + "px;");
    }

    public void setFont(String font) {
        stage.getScene().getRoot().setStyle("-fx-font-family: " + font + ";");
    }

    public void setLanguage(String language) {
        // TODO: Implement logic to set the language
    }

    public void setView(Route route) {
        logger.info("Setting view for route: " + route);
        Parent view = viewSuppliers.get(route).get();
        if (view != null) {
            if (route == Route.LOGIN) {
                Scene scene = new Scene(view, 800, 600);
                scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
                stage.setScene(scene);
            } else {
                IndexView newIndexView = new IndexView(this);
                newIndexView.setCenterContent(view);
                Scene scene = new Scene(newIndexView.getRoot(), 800, 600);
                scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
                stage.setScene(scene);
            }

            stage.setTitle("H.O.M.E - " + route);
            logger.info("View set successfully for route: " + route);
        } else {
            logger.severe("View not found for route: %s" + route);
            throw new IllegalArgumentException("View not found for route: " + route);
        }
    }

    private Parent getOrCreateIndexView() {
        indexView = new IndexView(this);
        return indexView.createIndexView();
    }

    public void loadSettings(int userId) {
        Settings settings = new Settings();
        if (settings.loadUserSettings(userId)) {
            if (settings.getDarkMode()) {
                enableDarkMode();
            } else {
                disableDarkMode();
            }
            setFontSize(settings.getFontSize());
            setFont(settings.getFont());
            setLanguage(settings.getLanguage());
        } else {
            logger.warning("Failed to load settings for user with id: " + userId);
        }
    }

    public int getCurrentUserId() {
        return currentUserId;
    }

    public void setCurrentUserId(int userId) {
        this.currentUserId = userId;
    }
}