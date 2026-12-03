
package com.spacestationescape;

import java.util.ArrayList;
import java.util.List;

/**
 * LeftRoomFactory
 * Part of the Factory Method design pattern.
 * Creates the Left room for each level.
 * Depending on the level, the room contains a Fuse,
 * an oxygen tank, or a math puzzle.
 *
 * @author Hugo Moral
 */
public class LeftRoomFactory extends RoomFactory {

    // Creates the correct Left room based on the level number.
    @Override
    public Room createRoom(int level) {

        // Level 1: put the Fuse in the Left room so Search can collect it.
        if (level == 1) {

            List<Item> items = new ArrayList<>();
            items.add(new Item("Fuse"));

            return new Room(
                    "Left",
                    "A dark storage room. Search the shelves for a fuse.",
                    items,
                    null
            );
        }

        // Level 2: put the first oxygen tank in the Left room.
        else if (level == 2) {

            List<Item> items = new ArrayList<>();
            items.add(new Item("Oxygen Tank - Left"));

            return new Room(
                    "Left",
                    "A storage cabinet contains the first oxygen tank.",
                    items,
                    null
            );
        }

        // Level 3: attach a puzzle to the Left room instead of an item.
        else if (level == 3) {

            List<Item> items = new ArrayList<>();

            // Station awards Engine Part - Left when this puzzle is solved.
            Puzzle puzzle = new Puzzle(
                    "4 + 5 = ?",
                    List.of("A) 7", "B) 9", "C) 11"),
                    "B) 9"
            );

            return new Room(
                    "Left",
                    "Solve 4 + 5 = ? to collect the left engine part.",
                    items,
                    puzzle
            );
        }

        // Prevents the creation of an invalid level.
        else {
            throw new IllegalArgumentException("Invalid level: " + level);
        }
    }
}
