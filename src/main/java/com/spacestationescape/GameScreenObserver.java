package com.spacestationescape;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;
import javafx.scene.control.ChoiceBox
import javafx.scene.control.Button;
import java.util.List;

/**
 * GameScreenObserver
 * Part of the Observer pattern, implements the GameObserver interface.
 * Responsible for keeping track of various game elements and updating the game's display / screen as needed.
 * Buttons act as the subscribers and are signalled when update() is called.
 *
 * @author Hudson Miller
 */
public class GameScreenObserver implements GameObserver {
    private final Station station;
    private final TextArea storyArea;
    private final Label levelLabel;
    private final ChoiceBox<String> answerBox;
    private final Button solveButton;
    private final List<Button> allButtons;

    public GameScreenObserver(
            Station station,
            TextArea storyArea,
            Label levelLabel,
            ChoiceBox<String> answerBox,
            Button solveButton,
            List<Button> allButtons) {
        this.station = station;
        this.storyArea = storyArea;
        this.levelLabel = levelLabel;
        this.answerBox = answerBox;
        this.solveButton = solveButton;
        this.allButtons = allButtons;
    }

    /**
     * Big update method
     *
     * Whenever the method is called, the game interface / screen will update its existing information and
     * display new story text, level labels and choices. Buttons will also be enabled or disabled accordingly;
     * the solve button remains active as long as a puzzle exists, while the rest of the buttons are only
     * disabled when the station signals that it's finished.
     *
     * The buttons act as the "subscribers" while the GameScreenObserver is the... observer in the pattern.
     */
    public void update() {
        storyArea.setText(station.getScreenText());
        levelLabel.setText("Level " + station.getCurrentLevel() + " - " + station.getStateName());
        // Dependency to Puzzle
        Puzzle puzzle = station.getCurrentPuzzle();
        answerBox.getSelectionModel().clearSelection();
        // After resetting answer box, update it with new choices / clear if puzzle is absent
        if (puzzle != null) {
            solveButton.setDisable(false);
            answerBox.getItems().addAll(puzzle.getChoices());
            System.out.println("Answers Added");
        }
        else {
            solveButton.setDisable(true);
            answerBox.getItems().clear();
            System.out.println("Answers Cleared");
        }
        // Disable buttons when the game ends
        if (station.isFinished()) {
            for (int i = o; i < allButtons.size(); i++) {
                allButtons.get(i).setDisable(true);
                choiceBox.setDisable(true);
                System.out.println("Keys (" + i + ")");
            }
            System.out.println("\"Hey man, the game is, like, over now o algo\"\n- Mateo Algo");
            System.out.println(
                    "⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" +
                    "⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢟⣫⣛⣝⣛⣯⣽⣟⣛⡿⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" +
                    "⣿⣿⣿⣿⣿⣿⣿⣿⢯⣴⣷⠶⡷⣶⣶⣶⣛⠽⣿⣻⣯⣮⠻⣿⣿⣿⣿⣿⣿⣿\n" +
                    "⣿⣿⣿⣿⣿⣿⣿⡿⡺⣪⣶⣿⣯⣿⣿⣟⠿⡻⢾⣟⣾⢿⣿⣙⢿⣻⣿⣿⣿⣿\n" +
                    "⣿⣿⣿⣿⡿⣛⣛⣩⣭⣟⡫⠾⣫⢣⣽⣺⣿⣿⣷⣶⡞⡑⢿⣯⣎⢿⣿⣿⣿⣿\n" +
                    "⣿⣿⣿⡏⢸⣿⢫⣟⠟⠿⣩⣷⣟⡸⣟⣾⡷⡛⠑⡻⢵⣿⣎⠻⣷⣎⣿⣿⣻⣿\n" +
                    "⣿⣿⡿⣿⡌⣋⣛⣛⡖⣯⡿⣿⣽⢷⣬⣍⣙⣓⢻⣾⣟⣯⣿⣗⡝⣮⢽⣿⣿⣿\n" +
                    "⣿⣿⣿⣿⡿⣱⣟⢰⣊⣉⣹⣯⣶⣤⣀⣉⡿⡿⣸⣿⡯⣟⡽⣽⣿⣎⢸⣿⣿⣿\n" +
                    "⣿⣿⣿⣷⢣⣿⣿⣷⣾⢾⣻⢷⢟⢞⣟⢷⣾⣟⣿⣽⣟⣿⢿⡿⣾⣿⢸⣿⣿⣿\n" +
                    "⣿⢿⣿⡿⣼⣿⣻⡞⠧⠋⣜⢌⢞⡞⢣⠹⢣⣹⡿⣾⣯⣿⣟⣿⣯⣿⢸⣿⣿⣿\n" +
                    "⣿⣻⣿⣇⢿⡗⢧⣹⣸⡨⢨⣺⡜⣌⣓⢣⢷⡩⢋⡟⡾⡷⣿⢝⠾⣿⢸⣿⣿⣿\n" +
                    "⣿⣿⣷⣯⢙⣽⣿⣿⣿⣿⣿⢶⣿⣾⣾⣿⣻⣟⢷⣞⢝⣇⢽⡦⡩⠩⢈⣽⣿⣿\n" +
                    "⣿⣿⣿⢻⢴⣿⡲⡇⡿⣫⢛⣟⢻⢟⣿⣗⣏⣝⢿⣿⡽⣽⢟⠵⡉⠘⣪⣹⣿⣿\n" +
                    "⣿⣿⣿⣿⣎⣿⡿⢸⢯⣿⣽⢯⢟⢾⢎⣿⣬⣫⣾⡷⣿⡐⠍⡞⣹⠱⠭⢿⣿⣿\n" +
                    "⣿⣿⣿⣿⡻⣼⢷⠿⢖⢷⠿⡕⣿⡷⣷⣮⢿⣫⡿⣽⣗⣵⡕⢇⠄⢜⣻⣿⣿⣿\n" +
                    "⣻⣿⣿⡽⣾⣋⢺⡿⣷⣯⢿⡾⣷⣽⡣⣿⣷⡹⣿⣋⡐⣛⣛⠴⠙⡻⣽⣿⣽⣿\n" +
                    "⣿⣿⣿⢺⡿⢮⠄⡻⢷⣿⣻⣻⣯⣿⣫⢺⣟⣧⡑⡢⠭⡮⠙⢜⡛⢷⣝⡫⣿⢽\n" +
                    "⣿⠿⢟⣓⣿⣷⣛⡢⠔⣥⡫⠫⡞⠱⣭⣽⣻⠇⢩⣜⠆⠢⢮⣅⣻⣿⣯⣿⣶⣝\n" +
                    "⣶⣿⣿⣯⡾⣳⣿⣻⣳⣴⡷⣽⣦⣾⣿⡽⡳⢟⣌⢄⣖⣝⣵⣿⢿⣵⣿⡾⣷⣿\n" +
                    "⢾⣷⣯⣯⢿⣷⣝⣯⣿⣽⣟⡿⡾⠗⠯⠘⠗⣀⢥⣞⢾⣯⢿⣾⢿⣯⣿⣽⡷⣿\n" +
                    "⣿⢷⣟⣷⢿⣷⢿⣾⣶⣷⣮⣯⣾⣵⣶⣼⣶⣯⣿⡿⣾⣟⣿⣽⢿⡷⣿⣽⣟⣯\n");
        }
        else {
            System.out.println("\"This is your reminder that the game isn't over o algo\"\n- Mateo Algo");
        }
    }

}
