package com.spacestationescape;
import java.util.List;
import java.util.ArrayList;

/**
 * Puzzle
 * Used for math puzzles within the game, stores a question, correct answer, and list of choices.
 * @author Hudson Miller
 */
public class Puzzle {
    // Using final to make these three variables constant. Doesn't really seem necessary though?
    private final String question;
    private final String correctAnswer;
    private final List<String> choices;
    private boolean solved;

    public Puzzle(
            String question,
            List<String> choices,
            String correctAnswer
    ) {
        this.question = question;
        this.choices = choices;
        this.correctAnswer = correctAnswer;
        solved = false;
    }

    /**
     * Getter for question
     * @return question
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Getter for choices
     * @return choices
     */
    public List<String> getChoices() {
        return choices;
    }

    /**
     * Getter for solved
     * @return solved
     */
    public boolean isSolved() {
        return solved;
    }

    /**
     * Takes the user's answer and compares it to the correct one.
     * @param answer
     * @return true if puzzle is not already solved and the user's answer is correct; false if not.
     */
    public boolean trySolve(String answer) {
        if (solved || (answer == null)) {
            return false;
        }
        else {
            if (answer.equals(correctAnswer)) {
                solved = true;
                return true;
            }
            else {
                return false;
            }
        }
    }
}
