package no.ntnu.idatx1005.demo.utils;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

/**
 * The SettingsView class represents the settings screen of the application.
 */
public class SettingsView {

    private final ViewManager viewManager;

    /**
     * Constructor for SettingsView.
     *
     * @param viewManager The ViewManager handling scene transitions.
     */
    public SettingsView(ViewManager viewManager) {
        this.viewManager = viewManager;
    }

    /**
     * Creates the settings view layout.
     *
     * @return A VBox containing the settings screen UI.
     */
    public VBox createSettingsView() {
        VBox root = new VBox(10);
        root.getStyleClass().add("settings-root");

        Label titleLabel = new Label("Settings");
        titleLabel.getStyleClass().add("settings-title");

        // Dark Mode Toggle
        Label darkModeLabel = new Label("Dark Mode:");
        ComboBox<String> darkModeComboBox = new ComboBox<>();
        darkModeComboBox.getItems().addAll("On", "Off");

        // Font Size Slider
        Label fontSizeLabel = new Label("Font Size:");
        Slider fontSizeSlider = new Slider(10, 30, 14);

        // Font Selection
        Label fontLabel = new Label("Font:");
        ComboBox<String> fontComboBox = new ComboBox<>();
        fontComboBox.getItems().addAll("Arial", "Verdana", "Tahoma");

        // Language Selection
        Label languageLabel = new Label("Language:");
        ComboBox<String> languageComboBox = new ComboBox<>();
        languageComboBox.getItems().addAll("English", "Norwegian");

        // Back Button
        Button backButton = new Button("Back");
        backButton.setOnAction(event -> viewManager.setView(Route.HOME));
        backButton.getStyleClass().add("button");

        // Layout
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(darkModeLabel, 0, 0);
        grid.add(darkModeComboBox, 1, 0);
        grid.add(fontSizeLabel, 0, 1);
        grid.add(fontSizeSlider, 1, 1);
        grid.add(fontLabel, 0, 2);
        grid.add(fontComboBox, 1, 2);
        grid.add(languageLabel, 0, 3);
        grid.add(languageComboBox, 1, 3);

        root.getChildren().addAll(titleLabel, grid, backButton);

        return root;
    }
}