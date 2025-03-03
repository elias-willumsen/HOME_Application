package no.ntnu.idatx1005.demo.utils;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;

import java.util.logging.Logger;

public class LoginView {

    private static final Logger logger = Logger.getLogger(LoginView.class.getName());
    private final ViewManager viewManager;

    /**
     * Constructor for the LoginView class.
     *
     * @param viewManager The view manager to use.
     */
    public LoginView(ViewManager viewManager) {
        this.viewManager = viewManager;
    }

    /**
     * Create the login view.
     *
     * @return The login view.
     */
    public BorderPane createLoginView() {
        logger.info("Creating login view");
        BorderPane root = new BorderPane();
        root.getStyleClass().add("login-root");

        // Header
        Label titleLabel = new Label("H.O.M.E");
        titleLabel.getStyleClass().add("header-label");

        BorderPane header = new BorderPane();
        header.setCenter(titleLabel);
        header.getStyleClass().add("header");

        // Login form
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        Label usernameLabel = new Label("Username:");
        grid.add(usernameLabel, 0, 0);

        TextField usernameField = new TextField();
        grid.add(usernameField, 1, 0);

        Label passwordLabel = new Label("Password:");
        grid.add(passwordLabel, 0, 1);

        PasswordField passwordField = new PasswordField();
        grid.add(passwordField, 1, 1);

        Button loginButton = new Button("Login");
        grid.add(loginButton, 1, 2);

        Label errorLabel = new Label();
        grid.add(errorLabel, 1, 3);

        loginButton.setOnAction(event -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            logger.info("Login button clicked");

            if (authenticate(username, password)) {
                logger.info("Authentication successful");
                errorLabel.setText("Login successful!");
                viewManager.setView(Route.HOME);
            } else {
                logger.warning("Authentication failed");
                errorLabel.setText("Invalid username or password.");
            }
        });

        root.setTop(header);
        root.setCenter(grid);

        return root;
    }

    private boolean authenticate(String username, String password) {
        // TODO: Replace with actual authentication logic
        return true;
    }
}