
package com.spacestationescape;

// Represents an item the player can collect during the game.
public class Item {

    // Stores the name of the item.
    private final String name;

    // Creates a new item with the given name.
    public Item(String name) {
        this.name = name;
    }

    // Returns the name of the item.
    public String getName() {
        return name;
    }
}
