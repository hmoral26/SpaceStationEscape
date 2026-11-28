
package com.spacestationescape;

// Defines how rooms are created for each level.
public abstract class RoomFactory {

    // Creates a room for the given level.
    // Each concrete factory will decide what room to create.
    public abstract Room createRoom(int level);
}
