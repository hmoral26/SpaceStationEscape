
package com.spacestationescape;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

// Creates the JavaFX interface for Space Station Escape.
public class Game extends Application {

    // Sets up the main game window.
    @Override
    public void start(Stage stage) {

        // Create the station that controls the game.
        Station station = new Station();

        // Displays the current level and station condition.
        Label levelLabel = new Label();

        // Displays the story, room, inventory, and messages.
        TextArea storyArea = new TextArea();
        storyArea.setEditable(false);
        storyArea.setWrapText(true);

        // Lets the player select an answer to a puzzle.
        ChoiceBox<String> answerBox = new ChoiceBox<>();
        answerBox.setPrefWidth(250);
        answerBox.setDisable(true);

        // Create the three movement buttons.
        Button moveLeftButton = new Button("Move Left");
        Button moveMiddleButton = new Button("Move Middle");
        Button moveRightButton = new Button("Move Right");

        // Create the three action buttons.
        Button searchButton = new Button("Search");
        Button useItemButton = new Button("Use Item");
        Button solveButton = new Button("Solve Puzzle");
        solveButton.setDisable(true);

        // Connect movement buttons to the Command pattern.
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
                        station, answerBox.getValue()
                ).execute());

        // Put the movement buttons in the first row.
        HBox movementRow = new HBox(
                10,
                moveLeftButton,
                moveMiddleButton,
                moveRightButton
        );

        // Put the action buttons in the second row.
        HBox actionRow = new HBox(
                10,
                searchButton,
                useItemButton,
                solveButton
        );

        // Put the puzzle answer box in the third row.
        HBox puzzleRow = new HBox(10, answerBox);

        // Combine all three rows at the bottom.
        VBox bottomControls = new VBox(
                10,
                movementRow,
                actionRow,
                puzzleRow
        );

        // Create the main window layout.
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        // Place the level label at the top.
        root.setTop(levelLabel);

        // Place the story area in the center.
        root.setCenter(storyArea);

        // Place all buttons and the answer box at the bottom.
        root.setBottom(bottomControls);

        // Add spacing between the main sections.
        BorderPane.setMargin(
                levelLabel, new Insets(0, 0, 10, 0)
        );

        BorderPane.setMargin(
                storyArea, new Insets(0, 0, 10, 0)
        );

        // Store all six buttons for the Observer.
        List<Button> allButtons = List.of(
                moveLeftButton,
                moveMiddleButton,
                moveRightButton,
                searchButton,
                useItemButton,
                solveButton
        );

        // Create the Observer that updates the JavaFX screen.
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

        // Display the starting level and room information.
        screenObserver.update();

        // Create and display the game window.
        Scene scene = new Scene(root, 760, 520);

        stage.setTitle("Space Station Escape");
        stage.setScene(scene);
        stage.show();
    }

    // Starts the JavaFX application.
    public static void main(String[] args) {
        launch(args);
    }
}
