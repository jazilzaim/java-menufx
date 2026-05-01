package com.example.menufx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    private static final String WELCOME_MESSAGE = "Welcome to JavaFX Application!";

    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText(WELCOME_MESSAGE);
    }
}
