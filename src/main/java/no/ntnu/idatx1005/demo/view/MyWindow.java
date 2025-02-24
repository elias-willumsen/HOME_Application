package no.ntnu.idatx1005.demo.view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MyWindow {

    @FXML
    private Label welcomeLabel;

    /**
     * Initialize window.
     */
    @FXML
    public void initialize() {
        welcomeLabel.setText("Hello World!");
    }
}