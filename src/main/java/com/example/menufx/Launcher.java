package com.example.menufx;

import javafx.application.Application;

/**
 * Dedicated launcher to avoid JavaFX module-path issues in some IDE setups.
 */
public class Launcher {
    private Launcher() {
        // Utility class.
    }

    public static void main(String[] args) {
        Application.launch(HelloApplication.class, args);
    }
}
