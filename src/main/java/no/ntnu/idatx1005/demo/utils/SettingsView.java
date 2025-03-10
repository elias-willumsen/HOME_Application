package no.ntnu.idatx1005.demo.utils;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import no.ntnu.idatx1005.demo.data.Settings;

import java.util.logging.Logger;

/**
 * The SettingsView class represents the settings screen of the application.
 */
public class SettingsView {

    private final ViewManager viewManager;
    private final Settings settings;

    private static final Logger logger = Logger.getLogger(SettingsView.class.getName());

    /**
     * Constructor for SettingsView.
     *
     * @param viewManager The ViewManager handling scene transitions.
     */
    public SettingsView(ViewManager viewManager) {
        this.viewManager = viewManager;
        this.settings = new Settings();
        this.settings.loadUserSettings(viewManager.getCurrentUserId());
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
        darkModeComboBox.setValue(settings.getDarkMode() ? "On" : "Off");

        // Font Size Slider
        Label fontSizeLabel = new Label("Font Size:");
        Slider fontSizeSlider = new Slider(10, 14, settings.getFontSize());
        Label fontSizeValueLabel = new Label(String.valueOf(settings.getFontSize()));
        fontSizeSlider.valueProperty().addListener((obs, oldVal, newVal) ->
                fontSizeValueLabel.setText(String.valueOf(newVal.intValue()))
        );

        // Font Selection
        Label fontLabel = new Label("Font:");
        ComboBox<String> fontComboBox = new ComboBox<>();
        fontComboBox.getItems().addAll("Arial", "Verdana", "Tahoma");
        fontComboBox.setValue(settings.getFont());

        // Language Selection
        Label languageLabel = new Label("Language:");
        ComboBox<String> languageComboBox = new ComboBox<>();
        languageComboBox.getItems().addAll("English", "Norwegian");
        languageComboBox.setValue(settings.getLanguage());

        // Save Button
        Button saveButton = new Button("Save");
        saveButton.setOnAction(event -> {
            logger.info("Saving settings");
            settings.setDarkMode("On".equals(darkModeComboBox.getValue()));
            settings.setFontSize((int) fontSizeSlider.getValue());
            settings.setFont(fontComboBox.getValue());
            settings.setLanguage(languageComboBox.getValue());
            settings.saveUserSettings(viewManager.getCurrentUserId());
            viewManager.loadSettings(viewManager.getCurrentUserId());
        });
        saveButton.getStyleClass().add("button");


        // Layout
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(darkModeLabel, 0, 0);
        grid.add(darkModeComboBox, 1, 0);
        grid.add(fontSizeLabel, 0, 1);
        grid.add(fontSizeSlider, 1, 1);
        grid.add(fontSizeValueLabel, 2, 1);
        grid.add(fontLabel, 0, 2);
        grid.add(fontComboBox, 1, 2);
        grid.add(languageLabel, 0, 3);
        grid.add(languageComboBox, 1, 3);

        root.getChildren().addAll(titleLabel, grid, saveButton);

        return root;
    }
}