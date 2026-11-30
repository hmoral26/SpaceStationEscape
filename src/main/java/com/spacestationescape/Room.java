
package com.spacestationescape;

import java.util.List;


/**
 * Room
 * Represents a room inside the space station.
 * Stores the room's name, description, available items,
 * and an optional puzzle.
 *
 * @author Hugo Moral
 */

public class Room {

    // Stores the room's name and description.
    private final String name;
    private final String description;

    // Stores the items available in this room.
    private final List<Item> items;

    // Stores a puzzle, or null if the room has no puzzle.
    private final Puzzle puzzle;

    // Creates a room with its description, items, and puzzle.
    public Room(String name, String description,
                List<Item> items, Puzzle puzzle) {

        this.name = name;
        this.description = description;
        this.items = items;
        this.puzzle = puzzle;
    }

    // Returns the room's name.
    public String getName() {
        return name;
    }

    // Returns the room's description.
    public String getDescription() {
        return description;
    }

    // Returns the items currently in this room.
    public List<Item> getItems() {
        return items;
    }

    // Returns the room's puzzle, or null if there is none.
    public Puzzle getPuzzle() {
        return puzzle;
    }
}
