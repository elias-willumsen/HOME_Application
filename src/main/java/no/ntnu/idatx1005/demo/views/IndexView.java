package no.ntnu.idatx1005.demo.views;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

/**
 * The IndexView class represents the main layout for the application.
 */
public class IndexView {

    private final ViewManager viewManager;
    private VBox sidebar;
    private BorderPane root;

    /**
     * Constructor for IndexView.
     *
     * @param viewManager The ViewManager handling scene transitions.
     */
    public IndexView(ViewManager viewManager) {
        this.viewManager = viewManager;
        this.root = createIndexView();
    }

    /**
     * Creates the index view layout.
     *
     * @return A new BorderPane containing the index layout.
     */
    public BorderPane createIndexView() {
        this.root = new BorderPane();
        root.getStyleClass().add("root");

        // Top Header
        ToggleButton toggleSidebarButton = new ToggleButton("☰");
        toggleSidebarButton.getStyleClass().add("menu-toggle");
        toggleSidebarButton.setOnAction(event -> {
            if (toggleSidebarButton.isSelected()) {
                root.setLeft(null);
            } else {
                root.setLeft(sidebar);
            }
        });

        Label titleLabel = new Label("H.O.M.E");
        titleLabel.getStyleClass().add("header-label");

        BorderPane header = new BorderPane();
        header.setLeft(toggleSidebarButton);
        header.setCenter(titleLabel);
        header.getStyleClass().add("header");

        // Sidebar with Buttons
        sidebar = new VBox(10);
        sidebar.getStyleClass().add("sidebar");

        Button addTaskButton = new Button("Manage tasks");
        addTaskButton.setOnAction(event -> viewManager.setView(Route.MANAGE_TASK));
        Button viewTasksButton = new Button("Home");
        viewTasksButton.setOnAction(event -> viewManager.setView(Route.TASKS));
        Button settingsButton = new Button("Settings");
        settingsButton.setOnAction(event -> viewManager.setView(Route.SETTINGS));
        Button ownTasksButton = new Button("Your tasks");
        ownTasksButton.setOnAction(event -> viewManager.setView(Route.OWN_TASKS));
        Button aboutButton = new Button("About");
        aboutButton.setOnAction(event -> viewManager.setView(Route.ABOUT));
        Button logoutButton = new Button("Log out");
        logoutButton.setOnAction(event -> {
            viewManager.setCurrentUserId(-1);
            viewManager.setView(Route.LOGIN);
        });

        styleButton(addTaskButton);
        styleButton(viewTasksButton);
        styleButton(settingsButton);
        styleButton(ownTasksButton);
        styleButton(logoutButton);
        styleButton(aboutButton);

        sidebar.getChildren().addAll(viewTasksButton, addTaskButton, ownTasksButton, settingsButton, aboutButton, logoutButton);

        root.setTop(header);
        root.setLeft(sidebar);

        return root;
    }

    /**
     * Sets the center content of the root layout.
     *
     * @param content The content to set in the center.
     */
    public void setCenterContent(Node content) {
        root.setCenter(content);
    }

    /**
     * Gets the root layout.
     *
     * @return The root BorderPane.
     */
    public BorderPane getRoot() {
        return root;
    }

    /**
     * Styles a button to look nice.
     *
     * @param button The button to style.
     */

    private void styleButton(Button button) { button.getStyleClass().addAll("button", "sidebar-button"); };
}