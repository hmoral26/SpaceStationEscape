
package com.spacestationescape;

/**
 * RoomFactory (Abstract Class)
 * Part of the Factory Method design pattern.
 * Defines the createRoom() method that concrete
 * room factories must implement.
 * Allows different rooms to be created for each level.
 *
 * @author Hugo Moral
 */
public abstract class RoomFactory {

    // Creates a room for the given level.
    // Each subclass chooses the room contents for the requested level.
    public abstract Room createRoom(int level);
}
