
package com.spacestationescape;

import java.util.ArrayList;
import java.util.List;

/**
 * RightRoomFactory
 * Part of the Factory Method design pattern.
 * Creates the Right room for each level.
 * Depending on the level, the room is empty,
 * contains an oxygen tank, or contains a math puzzle.
 *
 * @author Hugo Moral
 */
public class RightRoomFactory extends RoomFactory {

    // Creates the correct Right room based on the level number.
    @Override
    public Room createRoom(int level) {

        // Level 1: an empty room with nothing to collect.
        if (level == 1) {

            return new Room(
                    "Right",
                    "A quiet observation room. There are no useful items.",
                    new ArrayList<>(),
                    null
            );
        }

        // Level 2: put the second oxygen tank in the Right room.
        else if (level == 2) {

            List<Item> items = new ArrayList<>();
            items.add(new Item("Oxygen Tank - Right"));

            return new Room(
                    "Right",
                    "A supply rack contains the second oxygen tank.",
                    items,
                    null
            );
        }

        // Level 3: attach the other puzzle to the Right room.
        else if (level == 3) {

            List<Item> items = new ArrayList<>();

            // Station awards Engine Part - Right when this puzzle is solved.
            Puzzle puzzle = new Puzzle(
                    "3 × 4 = ?",
                    List.of("A) 10", "B) 12", "C) 14"),
                    "B) 12"
            );

            return new Room(
                    "Right",
                    "Solve 3 × 4 = ? to collect the right engine part.",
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
