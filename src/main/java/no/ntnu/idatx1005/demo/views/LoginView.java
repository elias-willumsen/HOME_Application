package no.ntnu.idatx1005.demo.views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import no.ntnu.idatx1005.demo.dao.DBConnectionProvider;
import no.ntnu.idatx1005.demo.dao.UserDAO;
import no.ntnu.idatx1005.demo.data.User;

import java.util.logging.Logger;

/**
 * The LoginView class represents the login view of the application.
 * This class is responsible for creating the UI elements for the login view.
 */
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
     * Creates the login view layout.
     *
     * @return A new BorderPane containing the login view layout.
     */
    public BorderPane createLoginView() {
        logger.info("Creating login view");
        BorderPane root = new BorderPane();
        root.getStyleClass().add("login-root");

        // Header
        Label titleLabel = new Label("H.O.M.E");
        titleLabel.getStyleClass().add("header-label");
        titleLabel.setStyle("-fx-text-fill: #ffffff;"); // Inline style as a fallback

        BorderPane header = new BorderPane();
        header.setCenter(titleLabel);
        header.getStyleClass().add("header");

        // Login form
        GridPane grid = new GridPane();
        grid.setHgap(15); // Consistent horizontal spacing
        grid.setVgap(10);
        grid.setMaxWidth(400); // Fixed width
        grid.setPrefWidth(400); // Fixed width
        grid.setPadding(new Insets(0, 0, 0, 0)); // Reset padding to avoid forcing left

        // Add column constraints to balance space
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(20); // Space for labels
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(80); // Space for fields and buttons
        grid.getColumnConstraints().addAll(col1, col2);

        // Username row
        Label usernameLabel = new Label("Username:");
        grid.add(usernameLabel, 0, 0);
        TextField usernameField = new TextField();
        grid.add(usernameField, 1, 0);

        // Password row
        Label passwordLabel = new Label("Password:");
        grid.add(passwordLabel, 0, 1);
        PasswordField passwordField = new PasswordField();
        grid.add(passwordField, 1, 1);

        // Buttons row with HBox for centering
        HBox buttonBox = new HBox(10); // 10px padding between buttons
        buttonBox.setAlignment(Pos.CENTER);
        Button loginButton = new Button("Login");
        loginButton.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(loginButton, Priority.ALWAYS); // Take half the space
        Button signUpButton = new Button("Sign Up");
        signUpButton.getStyleClass().add("sign-up-button");
        signUpButton.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(signUpButton, Priority.ALWAYS); // Take half the space
        buttonBox.getChildren().addAll(loginButton, signUpButton);
        grid.add(buttonBox, 1, 2); // Place HBox in the second column, third row

        Label errorLabel = new Label();
        errorLabel.getStyleClass().add("error-label");
        grid.add(errorLabel, 1, 3); // Error label below buttons

        // Action for Login button
        loginButton.setOnAction(event -> {
            String username = usernameField.getText().toLowerCase();
            String password = passwordField.getText();
            logger.info("Login button clicked");
            if (authenticate(username, password)) {
                logger.info("Authentication successful");
                errorLabel.setText("Login successful!");
                viewManager.setView(Route.TASKS);
                int userId = 1; // TODO: Replace with actual user ID
                viewManager.setCurrentUserId(userId);
                viewManager.loadSettings(userId);
            } else {
                logger.warning("Authentication failed");
                errorLabel.setText("Invalid username or password.");
            }
        });

        // Action for Sign Up button (example navigation)
        signUpButton.setOnAction(event -> {
            String username = usernameField.getText().toLowerCase();
            String password = passwordField.getText();
            logger.info("Register button clicked");
            if (register(username, password)) {
                logger.info("Registration successful");
                errorLabel.setText("Registration successful! Please log in.");
            } else {
                logger.warning("Registration failed");
                errorLabel.setText("Registration failed. Username may already be taken.");
            }
        });

        // Adjusted VBox for vertical and horizontal centering
        VBox centerContent = new VBox();
        centerContent.setAlignment(Pos.CENTER); // Ensure centering
        Region spacerTop = new Region();
        VBox.setVgrow(spacerTop, Priority.ALWAYS);
        Region spacerBottom = new Region();
        VBox.setVgrow(spacerBottom, Priority.ALWAYS);
        centerContent.getChildren().addAll(spacerTop, grid, spacerBottom);

        root.setTop(header);
        root.setCenter(centerContent);

        return root;
    }

    /**
     * Authenticates the user with the given username and password.
     *
     * @param username The username to authenticate.
     * @param password The password to authenticate.
     * @return True if the authentication is successful, false otherwise.
     */
    private boolean authenticate(String username, String password) {
        try {
            UserDAO userDAO = new UserDAO();
            User userFromDb = userDAO.getUserByUsername(username);

            if (userFromDb != null) {
                String hashedPassword = userDAO.hashPassword(password, userFromDb.getSalt());
                return hashedPassword.equals(userFromDb.getPassword());
            }
        } catch (Exception e) {
            logger.warning("Error during authentication");
            e.printStackTrace();
        }
        return false;
    }

    private boolean register(String username, String password) {
        try {
            if(!password.isEmpty() && password.length()>4 && password != null) {
                UserDAO userDAO = new UserDAO();
                User newUser = new User();
                newUser.setUsername(username);
                newUser.setPassword(password);
                User registeredUser = userDAO.addUser(newUser);
                logger.info("Adding user to database");
                return registeredUser.getUserId() != 0;
            } else {
                logger.info("Password must be longer then 4 characters");
                return false;
            }
        } catch (Exception e) {
            logger.warning("Error creating user");
            e.printStackTrace();
            return false;
        }
    }
}