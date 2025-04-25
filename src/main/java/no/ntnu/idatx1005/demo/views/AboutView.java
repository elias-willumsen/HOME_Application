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

    /// The view manager to use for navigation.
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
        titleLabel.getStyleClass().add("about-title");

        BorderPane header = new BorderPane();
        header.setCenter(titleLabel);
        header.getStyleClass().add("about-header");

        // Content
        VBox content = new VBox(10);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.CENTER);

        Label aboutText = new Label("H.O.M.E, the Household Organization and Management Engine " +
            "is a task management application designed to help you and your friends, dorm mates or " +
            "colleagues manage and distribute household tasks efficiently. \n\nH.O.M.E offers a " +
            "simple and intuitive solution for task management based on the principles of fair work " +
            "distribution between members of the household. The application takes into account both " +
            "the amount of tasks a household member does, and the difficulty of the tasks, and distributes " +
            "them thereafter. \n\nH.O.M.E is developed by Team 16, a Norwegian based software development group " +
            "at NTNU in Trondheim, Norway.");
        aboutText.getStyleClass().add("about-text");

        content.getChildren().add(aboutText);

        VBox headerWrapper = new VBox(header);
        headerWrapper.setPadding(new Insets(20, 40, 0, 40));
        root.setTop(headerWrapper);
        root.setCenter(content);

        return root;
    }
}