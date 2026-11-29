package com.spacestationescape;

/**
 * MoveCommand
 * Part of the Command pattern, implements the Command interface
 * Encapsulates movement into a command, associated with Station as it calls its moveToRoom() method on execution
 * @author Hudson Miller
 */
public class MoveCommand implements Command {
    private final Station station;
    private final String destination;

    public MoveCommand(Station station, String destination) {
        this.station = station;
        this.destination = destination;
    }

    /**
     * execute() method for Command pattern
     */
    public void execute() {
        station.moveToRoom(destination);
    }
}
