
package com.spacestationescape;





import javafx.scene.control.TextArea;
import javafx.scene.control.Label;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Button;
import java.util.List;

/**
 * GameScreenObserver
 * Part of the Observer design pattern.
 * Implements the GameObserver interface.
 *
 * Receives notifications from Station and updates
 * the JavaFX TextArea, Label, ChoiceBox, and buttons.
 * Also enables or disables controls depending on
 * the current puzzle and whether the game is finished.
 *
 * @author Hudson Miller
 */

// Updates the JavaFX screen whenever the game changes.
public class GameScreenObserver implements GameObserver {

    private final Player player;
    private final Station station;
    private final TextArea storyArea;
    private final Label levelLabel;
    private final ChoiceBox<String> answerBox;
    private final Button solveButton;
    private final Button searchButton;
    private final Button useButton;
    private final List<Button> allButtons;

    // Receives the station and the controls to update.
    public GameScreenObserver(
            Station station,
            TextArea storyArea,
            Label levelLabel,
            ChoiceBox<String> answerBox,
            Button solveButton,
            Button searchButton,
            Button useButton,
            List<Button> allButtons) {

        this.station = station;
        this.storyArea = storyArea;
        this.levelLabel = levelLabel;
        this.answerBox = answerBox;
        this.solveButton = solveButton;
        this.searchButton = searchButton;
        this.useButton = useButton;
        this.allButtons = allButtons;
        player = station.getPlayer();
    }

    // Refreshes the game screen after a player action.
    @Override
    public void update() {

        // Update the story and level information.
        storyArea.setText(station.getScreenText());

        levelLabel.setText(
                "Level " + station.getCurrentLevel()
                        + " - " + station.getStateName()
        );

        // Get the current puzzle, if one exists.
        Puzzle puzzle = station.getCurrentPuzzle();
        Room currentRoom = player.getCurrentRoom();

        // Remove old puzzle answers.
        answerBox.getItems().clear();
        answerBox.getSelectionModel().clearSelection();

        /**
         * SUPER HUDSON COMMENT
         * If the room is not the middle room AND player does not have an item,
         * disable the use item button.
         */
        if (currentRoom.getName().equals("Middle") && !(player.getInventory().isEmpty())) {
            useButton.setDisable(false);
        }
        else {
            useButton.setDisable(true);
        }
        /**
         * SUPER HUDSON COMMENT x2
         * If the room does not contain an item, disable the collect item button.
         */
        if (currentRoom.getItems().isEmpty()) {
            searchButton.setDisable(true);
        }
        else {
            searchButton.setDisable(false);
        }

        // Enable puzzle controls when a puzzle is available.
        if (puzzle != null && !station.isFinished()) {
            answerBox.getItems().addAll(puzzle.getChoices());
            answerBox.setDisable(false);
            solveButton.setDisable(false);
        } else {
            answerBox.setDisable(true);
            solveButton.setDisable(true);
        }

        // Disable every button when the player wins.
        if (station.isFinished()) {
            for (Button button : allButtons) {
                button.setDisable(true);
            }
        }
    }
}
