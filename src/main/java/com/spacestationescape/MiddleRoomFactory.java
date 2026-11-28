
package com.spacestationescape;

import java.util.ArrayList;

// Creates the Middle room for each level of the game.
public class MiddleRoomFactory extends RoomFactory {

    // Creates the correct Middle room based on the level number.
    @Override
    public Room createRoom(int level) {

        // Level 1: Middle room contains the locked door.
        if (level == 1) {

            return new Room(
                    "Middle",
                    "The emergency door is locked. Find a fuse in the Left room, then use it here.",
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
