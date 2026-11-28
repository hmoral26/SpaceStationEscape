
package com.spacestationescape;

// Represents Level 1 when the station is in critical condition.
public class CriticalState implements StationState {

    // Returns the name of this station state.
    @Override
    public String getName() {
        return "Critical";
    }

    // Returns the objective for Level 1.
    @Override
    public String getObjective() {
        return "Find the Fuse in the Left room and use it in Middle.";
    }

    // Checks if the player has the Fuse needed to complete Level 1.
    @Override
    public boolean canComplete(Player player) {
        return player.hasItem("Fuse");
    }
}
