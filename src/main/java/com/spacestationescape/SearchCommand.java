package com.spacestationescape;

/**
 * SearchCommand
 * Part of the Command pattern, implements the Command interface
 * Encapsulates the action of searching a room into a command, associated with Station as it calls its
 * searchRoom() method on execution
 * @author Hudson Miller
 */
public class SearchCommand implements Command {
    private final Station station;

    public SearchCommand(Station station) {
        this.station = station;
    }

    /**
     * execute() method for Command pattern
     */
    public void execute() {
        station.searchRoom();
    }
}
