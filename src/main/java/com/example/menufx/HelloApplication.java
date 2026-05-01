package com.example.menufx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class HelloApplication extends Application {
    private static final String TIMESTAMP_PATTERN = "yyyy-MM-dd HH:mm:ss";
    private static final String DATE_TIME_PREFIX = "Current Date/Time: ";
    private static final String WRITE_SUCCESS_MESSAGE = "Written to log.txt\n";
    private static final String WRITE_ERROR_MESSAGE = "Error writing to file.\n";
    private static final String NEW_LINE = "\n";
    private static final String FONT_FAMILY = "Consolas";
    private static final int FONT_SIZE = 14;
    private static final int WINDOW_WIDTH = 600;
    private static final int WINDOW_HEIGHT = 400;
    private static final double GREEN_MIN_HUE = 90.0;
    private static final double GREEN_HUE_RANGE = 60.0;
    private static final String APP_TITLE = "JavaFX Menu Demo";

    private TextArea textArea;
    private StackPane centerPane;
    private final Random random = new Random();
    private double initialGreenHue = -1.0;

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        initializeTextArea();
        root.setCenter(centerPane);
        root.setTop(buildMenuBar(primaryStage));

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setTitle(APP_TITLE);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void initializeTextArea() {
        textArea = new TextArea();
        textArea.setFont(Font.font(FONT_FAMILY, FONT_SIZE));
        centerPane = new StackPane(textArea);
    }

    private MenuBar buildMenuBar(Stage primaryStage) {
        MenuItem printDateTimeItem = new MenuItem("Print Date/Time");
        MenuItem writeLogItem = new MenuItem("Write to log.txt");
        MenuItem randomGreenHueItem = new MenuItem("Random Green Hue");
        MenuItem exitItem = new MenuItem("Exit");

        configureMenuActions(primaryStage, printDateTimeItem, writeLogItem, randomGreenHueItem, exitItem);

        Menu optionsMenu = new Menu("Options");
        optionsMenu.getItems().addAll(printDateTimeItem, writeLogItem, randomGreenHueItem, exitItem);

        MenuBar menuBar = new MenuBar();
        menuBar.getMenus().add(optionsMenu);
        return menuBar;
    }

    private void configureMenuActions(
            Stage primaryStage,
            MenuItem printDateTimeItem,
            MenuItem writeLogItem,
            MenuItem randomGreenHueItem,
            MenuItem exitItem
    ) {
        printDateTimeItem.setOnAction(event -> appendCurrentDateTime());
        writeLogItem.setOnAction(event -> writeTextAreaToLog());
        randomGreenHueItem.setOnAction(event -> applyRandomGreenHue(randomGreenHueItem));
        exitItem.setOnAction(event -> primaryStage.close());
    }

    private void appendCurrentDateTime() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern(TIMESTAMP_PATTERN));
        textArea.appendText(DATE_TIME_PREFIX + timestamp + NEW_LINE);
    }

    private void writeTextAreaToLog() {
        try (FileWriter writer = new FileWriter("log.txt")) {
            writer.write(textArea.getText());
            textArea.appendText(WRITE_SUCCESS_MESSAGE);
        } catch (IOException exception) {
            textArea.appendText(WRITE_ERROR_MESSAGE);
        }
    }

    private void applyRandomGreenHue(MenuItem randomGreenHueItem) {
        if (initialGreenHue < 0) {
            initialGreenHue = GREEN_MIN_HUE + random.nextDouble() * GREEN_HUE_RANGE;
            randomGreenHueItem.setText(String.format("Random Green Hue (%.1f°)", initialGreenHue));
        }

        Color greenColor = Color.hsb(initialGreenHue, 1.0, 1.0);
        centerPane.setStyle("-fx-background-color: " + toRgbString(greenColor) + ";");
    }

    private String toRgbString(Color c) {
        return String.format("rgb(%d,%d,%d)",
                (int) (c.getRed() * 255),
                (int) (c.getGreen() * 255),
                (int) (c.getBlue() * 255));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
