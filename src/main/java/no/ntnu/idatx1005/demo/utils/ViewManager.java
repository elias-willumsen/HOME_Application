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

/**
 * The ViewManager class is responsible for managing views in the application.
 */
public class ViewManager {
    private static final Logger logger = Logger.getLogger(ViewManager.class.getName());
    private final Stage stage;
    private final Map<Route, Supplier<Parent>> viewSuppliers = new HashMap<>();
    private Parent homeRoot;
    private IndexView indexView;
    private Task currentTask;
    private int currentUserId;

    /**
     * Constructor for the ViewManager.
     *
     * @param stage The main application stage.
     */
    public ViewManager(Stage stage) {
        this.stage = stage;
        this.indexView = new IndexView(this);
        initializeViews();
    }

    /**
     * Returns the current task.
     *
     * @return The current task.
     */
    public Task getCurrentTask() {
        return currentTask;
    }

    /**
     * Sets the current task.
     *
     * @param task The task to set as current.
     */
    public void setCurrentTask(Task task) {
        this.currentTask = task;
    }

    /**
     * Registers view suppliers to create views only when needed.
     */
    private void initializeViews() {
        viewSuppliers.put(Route.LOGIN, () -> new LoginView(this).createLoginView());
        viewSuppliers.put(Route.TASKS, () -> new TasksView(this).createTasksView());
        viewSuppliers.put(Route.HOME, this::getOrCreateIndexView);
        viewSuppliers.put(Route.SETTINGS, () -> new SettingsView(this).createSettingsView());
        viewSuppliers.put(Route.MANAGE_TASK, () ->  new ManageTaskView(this).createManageTaskView());
        viewSuppliers.put(Route.EDIT_TASK, () -> new EditTaskView(this, currentTask).createEditTaskView());
        viewSuppliers.put(Route.ADD_TASK, () -> new AddTaskView(this).createAddTaskView());
    }

    /**
     * Enables dark mode for the application.
     */
    public void enableDarkMode() {
        stage.getScene().getStylesheets().add(getClass().getResource("/dark-mode.css").toExternalForm());
    }

    /**
     * Disables dark mode for the application.
     */
    public void disableDarkMode() {
        stage.getScene().getStylesheets().remove(getClass().getResource("/dark-mode.css").toExternalForm());
    }

    /**
     * Sets the font size for the application.
     *
     * @param size The font size to set.
     */
    public void setFontSize(double size) {
        stage.getScene().getRoot().setStyle("-fx-font-size: " + size + "px;");
    }

    /**
     * Sets the font for the application.
     *
     * @param font The font to set.
     */
    public void setFont(String font) {
        stage.getScene().getRoot().setStyle("-fx-font-family: " + font + ";");
    }

    /**
     * Sets the language for the application.
     *
     * @param language The language to set.
     */
    public void setLanguage(String language) {
        // TODO: Implement logic to set the language
    }

    /**
     * Sets the current user id.
     *
     * @param userId The id of the current user.
     */
    public void setCurrentUserId(int userId) {
        this.currentUserId = userId;
    }

    /**
     * Returns the current user id.
     *
     * @return The id of the current user.
     */
    public int getCurrentUserId() {
        return currentUserId;
    }

    /**
     * Sets the active view.
     *
     * @param route The route to navigate to.
     */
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

    /**
     * Returns an existing HomeView or creates it if it does not exist.
     */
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
}