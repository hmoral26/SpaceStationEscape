
package com.spacestationescape;

// Represents Level 2 when the station has low power.
public class LowPowerState implements StationState {

    // Returns the name of this station state.
    @Override
    public String getName() {
        return "Low Power";
    }

    // Returns the objective for Level 2.
    @Override
    public String getObjective() {
        return "Find both oxygen tanks in the Left and Right rooms and use them in Middle.";
    }

    // Checks if the player has both oxygen tanks needed to complete Level 2.
    @Override
    public boolean canComplete(Player player) {
        return player.hasItem("Oxygen Tank - Left")
                && player.hasItem("Oxygen Tank - Right");
    }
}
