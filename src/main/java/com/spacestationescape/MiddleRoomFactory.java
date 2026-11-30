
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

    // Creates the correct Middle room based on the level number.
    @Override
    public Room createRoom(int level) {

        // Level 1: Middle room contains the locked door.
        if (level == 1) {

            return new Room(
                    "Middle",
                    "The emergency door is locked. Search the Left or Right room for the Fuse, then return here to use it.",
                    new ArrayList<>(),
                    null
            );
        }

        // Level 2: Middle room contains the oxygen system repair.
        else if (level == 2) {

            return new Room(
                    "Middle",
                    "The oxygen system needs two replacement tanks. Find one in each side room.",
                    new ArrayList<>(),
                    null
            );
        }

        // Level 3: Middle room contains the escape engine repair.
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
