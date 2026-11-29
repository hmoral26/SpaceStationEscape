package com.spacestationescape;

/**
 * SolvePuzzleCommand
 * Part of the Command pattern, implements the Command interface
 * Encapsulates the action of solving a puzzle into a command, associated with Station as it calls its
 * searchRoom() method on execution
 * @author Hudson Miller
 */
public class SolvePuzzleCommand implements Command {
    private final Station station;
    private final String answer;

    public SolvePuzzleCommand(Station station, String answer) {
        this.station = station;
        this.answer = answer;
    }

    /**
     * execute() method for Command pattern
     */
    private void execute(){
        station.solvePuzzle(answer);
    }
}
