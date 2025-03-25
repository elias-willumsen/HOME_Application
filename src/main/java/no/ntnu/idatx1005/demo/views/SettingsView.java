package no.ntnu.idatx1005.demo.views;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import no.ntnu.idatx1005.demo.dao.SettingsDAO;
import no.ntnu.idatx1005.demo.data.Settings;

import java.util.logging.Logger;

/**
 * The SettingsView class represents the settings view of the application.
 * This class is responsible for creating the UI elements for the settings view.
 */
public class SettingsView {

    private final ViewManager viewManager;
    private final Settings settings;

    private static final Logger logger = Logger.getLogger(SettingsView.class.getName());

    /**
     * Constructor for the SettingsView class.
     *
     * @param viewManager The view manager to use.
     */
    public SettingsView(ViewManager viewManager) {
        this.viewManager = viewManager;
        this.settings = new Settings();
        this.settings.loadUserSettings(viewManager.getCurrentUserId());
    }

    /**
     * Creates the settings view layout.
     *
     * @return A new VBox containing the settings view layout.
     */
    public VBox createSettingsView() {
        VBox root = new VBox(10);
        root.setAlignment(Pos.TOP_LEFT);
        root.getStyleClass().add("settings-root");

        Label titleLabel = new Label("Settings");
        titleLabel.getStyleClass().add("settings-title");

        HBox titleWrapper = new HBox(titleLabel);
        titleWrapper.setAlignment(Pos.TOP_LEFT);

        Label darkModeLabel = new Label("Dark Mode:");
        ComboBox<String> darkModeComboBox = new ComboBox<>();
        darkModeComboBox.getItems().addAll("On", "Off");
        darkModeComboBox.setValue(settings.getDarkMode() ? "On" : "Off");

        Label fontSizeLabel = new Label("Font Size:");
        Slider fontSizeSlider = new Slider(10, 14, settings.getFontSize());
        Label fontSizeValueLabel = new Label(String.valueOf(settings.getFontSize()));
        fontSizeSlider.valueProperty().addListener((obs, oldVal, newVal) ->
                fontSizeValueLabel.setText(String.valueOf(newVal.intValue()))
        );

        Label fontLabel = new Label("Font:");
        ComboBox<String> fontComboBox = new ComboBox<>();
        fontComboBox.getItems().addAll("Arial", "Verdana", "Tahoma");
        fontComboBox.setValue(settings.getFont());

        Label languageLabel = new Label("Language:");
        ComboBox<String> languageComboBox = new ComboBox<>();
        languageComboBox.getItems().addAll("English", "Norwegian");
        languageComboBox.setValue(settings.getLanguage());

        Button saveButton = new Button("Save");
        HBox saveButtonWrapper = new HBox(saveButton);
        saveButtonWrapper.setAlignment(Pos.CENTER_LEFT);

        saveButton.setOnAction(event -> {
            logger.info("Saving settings");
            SettingsDAO settingsDAO = new SettingsDAO();
            settings.setDarkMode("On".equals(darkModeComboBox.getValue()));
            settings.setFontSize((int) fontSizeSlider.getValue());
            settings.setFont(fontComboBox.getValue());
            settings.setLanguage(languageComboBox.getValue());
            if (settings.saveUserSettings(viewManager.getCurrentUserId())) {
                logger.info("Settings saved successfully");
                viewManager.loadSettings(viewManager.getCurrentUserId());
                settingsDAO.saveUserSettings(settings, viewManager.getCurrentUserId());
            } else {
                logger.warning("Failed to save settings");
            }
            viewManager.setFontSize(settings.getFontSize());
            viewManager.setFont(settings.getFont());
        });
        saveButton.getStyleClass().add("button");

        GridPane grid = new GridPane();
        grid.getStyleClass().add("settings-container");

        grid.setAlignment(Pos.TOP_LEFT);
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

        root.getChildren().addAll(titleWrapper, grid, saveButtonWrapper);

        return root;
    }
}