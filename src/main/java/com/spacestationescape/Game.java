
package com.spacestationescape;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

/**
 * Game
 * Main JavaFX application for Space Station Escape.
 * Creates the game window, buttons, story area,
 * level label, and puzzle answer selector.
 *
 * Uses Command objects to handle player actions.
 * Registers GameScreenObserver to update the interface
 * whenever the station changes.
 *
 * @author Hudson and Hugo
 */

// Creates the JavaFX interface for Space Station Escape.
public class Game extends Application {

    // Creates the game window, controls, and layout.
    @Override
    public void start(Stage stage) {

        // Create the station that controls the game.
        Station station = new Station();

        // Create the label that displays the current level.
        Label levelLabel = new Label();

        // Center the level label and make it easier to read.
        levelLabel.setMaxWidth(Double.MAX_VALUE);
        levelLabel.setAlignment(Pos.CENTER);
        levelLabel.setStyle(
                "-fx-font-size: 21px; -fx-font-weight: bold;"
        );

        // Create the main area for the story and game information.
        TextArea storyArea = new TextArea();

        // The player can read the text but cannot edit it.
        storyArea.setEditable(false);
        storyArea.setWrapText(true);

        // Make the story text easier to read.
        storyArea.setStyle("-fx-font-size: 15px;");

        // Create the box for selecting puzzle answers.
        ChoiceBox<String> answerBox = new ChoiceBox<>();

        // Give the answer box a consistent size.
        answerBox.setPrefWidth(300);
        answerBox.setPrefHeight(38);
        answerBox.setStyle("-fx-font-size: 14px;");

        // Disable puzzle answers until a puzzle is available.
        answerBox.setDisable(true);

        // Create the three movement buttons.
        Button moveLeftButton = new Button("Move Left");
        Button moveMiddleButton = new Button("Move Middle");
        Button moveRightButton = new Button("Move Right");

        // Create the three action buttons.
        Button searchButton = new Button("Search");
        Button useItemButton = new Button("Use Item");
        Button solveButton = new Button("Solve Puzzle");

        // Disable the Solve Puzzle button initially.
        solveButton.setDisable(true);

        // Store all six buttons in one list.
        // The Observer also uses this list when the game ends.
        List<Button> allButtons = List.of(
                moveLeftButton,
                moveMiddleButton,
                moveRightButton,
                searchButton,
                useItemButton,
                solveButton
        );

        // Give all buttons the same width, height, and font size.
        for (Button button : allButtons) {
            button.setPrefWidth(140);
            button.setPrefHeight(38);
            button.setStyle("-fx-font-size: 14px;");
        }

        // Connect each movement button to the Command pattern.
        moveLeftButton.setOnAction(e ->
                new MoveCommand(station, "Left").execute());

        moveMiddleButton.setOnAction(e ->
                new MoveCommand(station, "Middle").execute());

        moveRightButton.setOnAction(e ->
                new MoveCommand(station, "Right").execute());

        // Connect the Search button to its Command.
        searchButton.setOnAction(e ->
                new SearchCommand(station).execute());

        // Connect the Use Item button to its Command.
        useItemButton.setOnAction(e ->
                new UseItemCommand(station).execute());

        // Send the selected puzzle answer to its Command.
        solveButton.setOnAction(e ->
                new SolvePuzzleCommand(
                        station,
                        answerBox.getValue()
                ).execute());

        // Create a horizontal row for the movement buttons.
        HBox movementRow = new HBox(
                12,
                moveLeftButton,
                moveMiddleButton,
                moveRightButton
        );

        // Center the movement buttons horizontally.
        movementRow.setAlignment(Pos.CENTER);

        // Create a horizontal row for the action buttons.
        HBox actionRow = new HBox(
                12,
                searchButton,
                useItemButton,
                solveButton
        );

        // Center the action buttons horizontally.
        actionRow.setAlignment(Pos.CENTER);

        // Create a row for the puzzle answer box.
        HBox puzzleRow = new HBox(12, answerBox);

        // Center the puzzle answer box horizontally.
        puzzleRow.setAlignment(Pos.CENTER);

        // Place the three control rows vertically.
        VBox bottomControls = new VBox(
                12,
                movementRow,
                actionRow,
                puzzleRow
        );

        // Center all controls and add some space above them.
        bottomControls.setAlignment(Pos.CENTER);
        bottomControls.setPadding(new Insets(16, 0, 0, 0));

        // Create the layout that holds the game interface.
        BorderPane gameLayout = new BorderPane();

        // Limit the layout width and height on large screens.
        // This prevents the interface from stretching too much.
        gameLayout.setMaxWidth(950);
        gameLayout.setMaxHeight(730);
        gameLayout.setPrefHeight(650);

        // Add padding and a simple white background.
        gameLayout.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 12;"
                        + "-fx-border-color: #d6dce5;"
                        + "-fx-border-radius: 12;"
                        + "-fx-padding: 18;"
        );

        // Place the level label at the top.
        gameLayout.setTop(levelLabel);

        // Place the story TextArea in the center.
        gameLayout.setCenter(storyArea);

        // Place the centered buttons at the bottom.
        gameLayout.setBottom(bottomControls);

        // Add spacing beneath the level label.
        BorderPane.setMargin(
                levelLabel,
                new Insets(0, 0, 14, 0)
        );

        // Create a container for centering the game layout.
        // StackPane keeps the game centered when resized.
        StackPane root = new StackPane(gameLayout);

        // Center the whole interface horizontally and vertically.
        StackPane.setAlignment(gameLayout, Pos.CENTER);

        // Add space between the game panel and window edges.
        root.setPadding(new Insets(20));

        // Give the outer window a light background.
        root.setStyle("-fx-background-color: #eef2f7;");

        // Create the Observer that updates the game screen.
        GameScreenObserver screenObserver =
                new GameScreenObserver(
                        station,
                        storyArea,
                        levelLabel,
                        answerBox,
                        solveButton,
                        allButtons
                );

        // Register the Observer with the station.
        station.addObserver(screenObserver);

        // Show the starting level and introduction.
        screenObserver.update();

        // Create the game scene.
        Scene scene = new Scene(root, 1000, 750);

        // Set a minimum window size to keep controls visible.
        stage.setMinWidth(650);
        stage.setMinHeight(500);

        // Set the window title and display the application.
        stage.setTitle("Space Station Escape");
        stage.setScene(scene);
        stage.show();
    }

    // Starts the JavaFX application.
    public static void main(String[] args) {
        launch(args);
    }
}
