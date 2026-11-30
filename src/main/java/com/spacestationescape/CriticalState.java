
package com.spacestationescape;

/**
 * CriticalState
 * Part of the State design pattern.
 * Represents Level 1 of the game.
 * Checks whether the player has collected the Fuse
 * needed to repair the emergency door.
 *
 * @author Hugo Moral
 */
public class CriticalState implements StationState {

    // Returns the name of this station state.
    @Override
    public String getName() {
        return "Critical";
    }

    // Returns the objective for Level 1.
    @Override
    public String getObjective() {
        return "Search the side rooms for the Fuse, then use it in Middle.";
    }

    // Checks if the player has the Fuse needed to complete Level 1.
    @Override
    public boolean canComplete(Player player) {
        return player.hasItem("Fuse");
    }
}
