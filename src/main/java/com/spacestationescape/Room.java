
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

    // Collectible items: Search removes items from this list when picked up.
    private final List<Item> items;

    // Optional puzzle: present in the side rooms during Level 3.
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

    // Search uses this list to find and remove available items.
    public List<Item> getItems() {
        return items;
    }

    // Puzzle solving uses this to find the current room's puzzle.
    public Puzzle getPuzzle() {
        return puzzle;
    }
}
