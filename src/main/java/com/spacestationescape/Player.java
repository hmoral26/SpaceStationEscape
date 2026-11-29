package com.spacestationescape;
import java.util.List;
import java.util.ArrayList;

/**
 * Player
 * Stores the current room the user is visiting and a list of collected items.
 * @author Hudson Miller
 */
public class Player {
    private Room currentRoom;
    private List<Item> inventory;

    public Player(Room startingRoom) {
        currentRoom = startingRoom;
        inventory = new ArrayList<>();
    }

    /**
     * @return the current room
     */
    public Room getCurrentRoom() {
        return currentRoom;
    }

    /**
     * Sets the current room
     * @param room
     */
    public void setCurrentRoom(Room room) {
        currentRoom = room;
    }

    /**
     * Adds a specified item to the inventory
     * @param item
     */
    public void addItem(Item item) {
        inventory.add(item);
    }

    /**
     * Checks if a specified item is in the inventory.
     * @param name
     * @return true if an item's name matches that of the parameter; else, return false.
     */
    public boolean hasItem(String name) {
        for(int i = 0; i < inventory.size(); i++) {
            if inventory.get(i).getName().equals(name) {
                return true;
            }
            else {
                return false;
            }
        }
    }

    /**
     * Removes a specified item from the inventory.
     * @param name
     * @return true if item is removed, false it not.
     */
    public boolean removeItem(String name) {
        for(int i = 0; i < inventory.size(); i++) {
            if inventory.get(i).getName().equals(name) {
                inventory.remove(i);
                return true;
            }
            else {
                return false;
            }
        }
    }

    /**
     * @return the inventory.
     */
    public List<Item> getInventory() {
        return inventory;
    }
}
