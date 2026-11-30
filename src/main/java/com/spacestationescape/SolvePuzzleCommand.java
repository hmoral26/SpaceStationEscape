
package com.spacestationescape;


/**
 * SolvePuzzleCommand
 * Part of the Command design pattern.
 * Implements the Command interface.
 * Stores the player's selected puzzle answer
 * and passes it to Station using solvePuzzle().
 *
 * @author Hudson Miller
 */

public class SolvePuzzleCommand implements Command {

    private final Station station;
    private final String answer;

    // Stores the station and the player's selected answer.
    public SolvePuzzleCommand(Station station, String answer) {
        this.station = station;
        this.answer = answer;
    }

    // Executes the puzzle-solving action.
    @Override
    public void execute() {
        station.solvePuzzle(answer);
    }
}
