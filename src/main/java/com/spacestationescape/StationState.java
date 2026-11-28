
package com.spacestationescape;

// Defines the behavior required for each station state.
public interface StationState {

    // Returns the name of the current station state.
    String getName();

    // Returns the objective the player must complete.
    String getObjective();

    // Checks if the player has the items needed to finish the level.
    boolean canComplete(Player player);
}
