package com.spacestationescape;

/**
 * UseItemCommand
 * Part of the Command pattern, implements the Command interface
 * Encapsulates using an item into a command, associated with Station as it calls its useItems()
 * method on execution
 * @author Hudson Miller
 */
public class UseItemCommand implements Command {
    private final Station station;

    public UseItemCommand(Station station) {
        this.station = station;
    }

    /**
     * execute() method for Command pattern
     */
    public void execute() {
        station.useItems();
    }
}
