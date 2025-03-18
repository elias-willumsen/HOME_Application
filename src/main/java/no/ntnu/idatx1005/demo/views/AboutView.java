package no.ntnu.idatx1005.demo.views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

/**
 * The AboutView class represents the about view of the application.
 */
public class AboutView {

    private final ViewManager viewManager;

    /**
     * Constructor for the AboutView class.
     *
     * @param viewManager The view manager to use.
     */
    public AboutView(ViewManager viewManager) {
        this.viewManager = viewManager;
    }

    /**
     * Creates the about view layout.
     *
     * @return A new BorderPane containing the about view layout.
     */
    public BorderPane createAboutView() {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("about-root");

        // Header
        Label titleLabel = new Label("About H.O.M.E");
        titleLabel.getStyleClass().add("header-label");

        BorderPane header = new BorderPane();
        header.setCenter(titleLabel);
        header.getStyleClass().add("header");

        // Content
        VBox content = new VBox(10);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.CENTER);

        Label aboutText = new Label("H.O.M.E is a task management application designed to help you manage your tasks efficiently.");
        aboutText.getStyleClass().add("about-text");

        content.getChildren().add(aboutText);

        root.setTop(header);
        root.setCenter(content);

        return root;
    }
}