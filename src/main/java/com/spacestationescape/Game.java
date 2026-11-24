
package com.spacestationescape;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Game extends Application {

    @Override
    public void start(Stage stage) {
        // Create the main layout
        BorderPane root = new BorderPane();

        // Temporary text to test JavaFX
        Label label = new Label("Space Station Escape Game");
        root.setCenter(label);

        // Set up the window
        Scene scene = new Scene(root, 760, 520);
        stage.setTitle("Space Station Escape");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
