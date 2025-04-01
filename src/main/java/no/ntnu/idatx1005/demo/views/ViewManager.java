package no.ntnu.idatx1005.demo.views;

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
 * The ViewManager class is responsible for managing the views of the application.
 */
public class ViewManager {
    private static final Logger logger = Logger.getLogger(ViewManager.class.getName());
    private final Stage stage;
    private final Map<Route, Supplier<Parent>> viewSuppliers = new HashMap<>();
    private IndexView indexView;
    private Task currentTask;
    private int currentUserId;

    /**
     * Constructor for the ViewManager class.
     *
     * @param stage The stage to set the views on.
     */
    public ViewManager(Stage stage) {
        this.stage = stage;
        this.indexView = new IndexView(this);
        initializeViews();
    }

    /**
     * Gets the current task.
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
     * Initializes the views.
     */
    private void initializeViews() {
        viewSuppliers.put(Route.LOGIN, () -> new LoginView(this).createLoginView());
        viewSuppliers.put(Route.TASKS, () -> new TasksView(this).createTasksView());
        viewSuppliers.put(Route.HOME, this::getOrCreateIndexView);
        viewSuppliers.put(Route.SETTINGS, () -> new SettingsView(this).createSettingsView());
        viewSuppliers.put(Route.MANAGE_TASK, () -> new ManageTaskView(this).createManageTaskView());
        viewSuppliers.put(Route.EDIT_TASK, () -> new EditTaskView(this, currentTask).createEditTaskView());
        viewSuppliers.put(Route.ADD_TASK, () -> new AddTaskView(this).createAddTaskView());
        viewSuppliers.put(Route.OWN_TASKS, () -> new OwnTasksView(this, currentUserId).createOwnTasksView());
        viewSuppliers.put(Route.ABOUT, () -> new AboutView(this).createAboutView());
    }
    /**
     * Enables dark mode.
     */
    public void enableDarkMode() {
        stage.getScene().getStylesheets().add(getClass().getResource("/dark-mode.css").toExternalForm());
    }

    /**
     * Disables dark mode.
     */
    public void disableDarkMode() {
        stage.getScene().getStylesheets().remove(getClass().getResource("/dark-mode.css").toExternalForm());
    }

    /**
     * Sets the font size.
     *
     * @param size The size to set.
     */
    public void setFontSize(double size) {
        stage.getScene().getRoot().setStyle("-fx-font-size: " + size + "px;");
    }

    /**
     * Sets the font.
     *
     * @param font The font to set.
     */
    public void setFont(String font) {
        stage.getScene().getRoot().setStyle("-fx-font-family: " + font + ";");
    }

    /**
     * Sets the language.
     *
     * @param language The language to set.
     */
    public void setLanguage(String language) {
        // TODO: Implement logic to set the language
    }

    /**
     * Sets the view for a given route.
     *
     * @param route The route to set the view for.
     */
    public void setView(Route route) {
        logger.info(() -> "Setting view for route: " + route);
        Parent view = viewSuppliers.get(route).get();
        if (view != null) {
            Scene scene;
            if (route == Route.LOGIN) {
                scene = new Scene(view, 1000, 800);
            } else {
                IndexView newIndexView = new IndexView(this);
                newIndexView.setCenterContent(view);
                scene = new Scene(newIndexView.getRoot(), 1000, 800);
            }

            scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
            applySettingsToScene(scene, currentUserId);

            stage.setScene(scene);
            stage.setTitle("H.O.M.E - " + route);
            logger.info(() ->"View set successfully for route: " + route);
        } else {
            logger.severe(() -> "View not found for route: %s" + route);
            throw new IllegalArgumentException("View not found for route: " + route);
        }
    }

    /**
     * Gets or creates the index view.
     *
     * @return The index view.
     */
    private Parent getOrCreateIndexView() {
        indexView = new IndexView(this);
        return indexView.createIndexView();
    }

    public void applySettingsToScene(Scene scene, int userId) {
        Settings settings = new Settings();
        if (settings.loadUserSettings(userId)) {
            if (settings.getDarkMode()) {
                scene.getStylesheets().add(getClass().getResource("/dark-mode.css").toExternalForm());
            } else {
                scene.getStylesheets().remove(getClass().getResource("/dark-mode.css").toExternalForm());
            }
            scene.getRoot().setStyle(
                "-fx-font-size: " + settings.getFontSize() + "px;" +
                    "-fx-font-family: '" + settings.getFont() + "';"
            );
            setLanguage(settings.getLanguage());
        } else {
            logger.warning("Failed to load settings for user ID: " + userId);
        }
    }

    /**
     * Loads the settings for a given user.
     *
     * @param userId The ID of the user to load settings for.
     */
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
            logger.warning(() -> "Failed to load settings for user with id: " + userId);
        }
    }

    /**
     * Gets the current user ID.
     *
     * @return The current user ID.
     */
    public int getCurrentUserId() {
        return currentUserId;
    }

    /**
     * Sets the current user ID.
     *
     * @param userId The user ID to set as current.
     */
    public void setCurrentUserId(int userId) {
        this.currentUserId = userId;
    }
}