
package com.spacestationescape;

/**
 * Item
 * Represents an item that the player can collect.
 * Stores the item's name so it can be identified
 * in the player's inventory.
 *
 * @author Hugo Moral
 */
public class Item {

    // Inventory checks and item removal identify each item by its name.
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
