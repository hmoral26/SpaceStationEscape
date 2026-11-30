
package com.spacestationescape;


/**
 * Player
 * Represents the player in Space Station Escape.
 * Stores the player's current room and inventory.
 * Provides methods for collecting, checking,
 * and removing items during the game.
 *
 * @author Hudson Miller
 */

import java.util.List;
import java.util.ArrayList;

// Stores the player's current room and collected items.
public class Player {

    private Room currentRoom;
    private List<Item> inventory;

    // Creates a player in the starting room.
    public Player(Room startingRoom) {
        currentRoom = startingRoom;
        inventory = new ArrayList<>();
    }

    // Returns the player's current room.
    public Room getCurrentRoom() {
        return currentRoom;
    }

    // Changes the player's current room.
    public void setCurrentRoom(Room room) {
        currentRoom = room;
    }

    // Adds an item to the player's inventory.
    public void addItem(Item item) {
        inventory.add(item);
    }

    // Checks whether the player has an item with this name.
    public boolean hasItem(String name) {
        for (Item item : inventory) {
            if (item.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    // Removes the first matching item from the inventory.
    public boolean removeItem(String name) {
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).getName().equals(name)) {
                inventory.remove(i);
                return true;
            }
        }
        return false;
    }

    // Returns the player's inventory.
    public List<Item> getInventory() {
        return inventory;
    }
}
