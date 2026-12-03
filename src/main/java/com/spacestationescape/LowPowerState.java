
package com.spacestationescape;

/**
 * LowPowerState
 * Part of the State design pattern.
 * Represents Level 2 of the game.
 * Checks whether the player has collected both
 * oxygen tanks needed to repair the oxygen system.
 *
 * @author Hugo Moral
 */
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

    // Level 2 requirement: both the Left and Right oxygen tanks are needed.
    @Override
    public boolean canComplete(Player player) {
        return player.hasItem("Oxygen Tank - Left")
                && player.hasItem("Oxygen Tank - Right");
    }
}
