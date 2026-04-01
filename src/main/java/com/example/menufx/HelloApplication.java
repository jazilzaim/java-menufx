package com.example.menufx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;



import java.io.IOException;


public class HelloApplication extends Application {

    private TextArea textArea;
    private double initialGreenHue = -1;   // store the first random hue for this run
    private Random random = new Random();

    @Override
    public void start(Stage primaryStage) {

        // --- UI ELEMENTS ---
        textArea = new TextArea();
        textArea.setFont(Font.font("Consolas", 14));

        StackPane centerPane = new StackPane(textArea);

        BorderPane root = new BorderPane();
        root.setCenter(centerPane);

        // --- MENU BAR ---
        MenuBar menuBar = new MenuBar();
        Menu menu = new Menu("Options");

        MenuItem item1 = new MenuItem("Print Date/Time");
        MenuItem item2 = new MenuItem("Write to log.txt");
        MenuItem item3 = new MenuItem("Random Green Hue");
        MenuItem item4 = new MenuItem("Exit");

        menu.getItems().addAll(item1, item2, item3, item4);
        menuBar.getMenus().add(menu);

        root.setTop(menuBar);

        // --- MENU ACTIONS ---

        // 1. Print date/time
        item1.setOnAction(e -> {
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            textArea.appendText("Current Date/Time: " + timestamp + "\n");
        });

        // 2. Write textArea contents to log.txt
        item2.setOnAction(e -> {
            try (FileWriter writer = new FileWriter("log.txt")) {
                writer.write(textArea.getText());
                textArea.appendText("Written to log.txt\n");
            } catch (IOException ex) {
                textArea.appendText("Error writing to file.\n");
            }
        });

        // 3. Random green hue background
        item3.setOnAction(e -> {
            // Generate the hue only once per program execution
            if (initialGreenHue < 0) {
                initialGreenHue = 90 + random.nextDouble() * 60;  // 90–150° = green range
                item3.setText(String.format("Random Green Hue (%.1f°)", initialGreenHue));
            }

            // Convert hue to a JavaFX Color
            Color greenColor = Color.hsb(initialGreenHue, 1.0, 1.0);

            // Apply background color
            centerPane.setStyle("-fx-background-color: " + toRgbString(greenColor) + ";");
        });

        // 4. Exit program
        item4.setOnAction(e -> {
            primaryStage.close();
        });

        // --- SCENE ---
        Scene scene = new Scene(root, 600, 400);
        primaryStage.setTitle("JavaFX Menu Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Convert Color to CSS rgb() string
    private String toRgbString(Color c) {
        return String.format("rgb(%d,%d,%d)",
                (int)(c.getRed() * 255),
                (int)(c.getGreen() * 255),
                (int)(c.getBlue() * 255));
    }

    public static void main(String[] args) {
        launch(args);
    }
}

