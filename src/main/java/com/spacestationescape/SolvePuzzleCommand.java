
package com.spacestationescape;

// Command that sends a puzzle answer to the station.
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
