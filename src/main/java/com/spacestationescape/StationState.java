
package com.spacestationescape;


/**
 * StationState (Interface)
 * Part of the State design pattern.
 * Defines the methods that every station state must implement.
 * Each state provides its name, objective, and
 * requirements for completing its level.
 *
 * @author Hugo Moral
 */

public interface StationState {

    // Returns the name of the current station state.
    String getName();

    // Returns the objective the player must complete.
    String getObjective();

    // Checks if the player has the items needed to finish the level.
    boolean canComplete(Player player);
}
