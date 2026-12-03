
package com.spacestationescape;

import java.util.ArrayList;

/**
 * MiddleRoomFactory
 * Part of the Factory Method design pattern.
 * Creates the Middle room for each level.
 * The Middle room is where the player uses collected
 * items to repair systems and advance through the game.
 *
 * @author Hugo Moral
 */
public class MiddleRoomFactory extends RoomFactory {

    // Create the repair room for the current level; no collectible items here.
    @Override
    public Room createRoom(int level) {

        // Level 1: the emergency door is repaired here using the Fuse.
        if (level == 1) {

            return new Room(
                    "Middle",
                    "The emergency door is locked. Search the Left or Right room for the Fuse, then return here to use it.",
                    new ArrayList<>(),
                    null
            );
        }

        // Level 2: the two oxygen tanks are used here.
        else if (level == 2) {

            return new Room(
                    "Middle",
                    "The oxygen system needs two replacement tanks. Find one in each side room.",
                    new ArrayList<>(),
                    null
            );
        }

        // Level 3: both engine parts are used here to finish the game.
        else if (level == 3) {

            return new Room(
                    "Middle",
                    "The escape engine needs two parts. Solve the puzzles in Left and Right.",
                    new ArrayList<>(),
                    null
            );
        }

        // Prevents the creation of an invalid level.
        else {
            throw new IllegalArgumentException("Invalid level: " + level);
        }
    }
}
