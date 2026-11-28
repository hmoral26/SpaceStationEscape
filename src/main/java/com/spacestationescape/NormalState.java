
package com.spacestationescape;

// Represents Level 3 when the station is in normal condition.
public class NormalState implements StationState {

    // Returns the name of this station state.
    @Override
    public String getName() {
        return "Normal";
    }

    // Returns the objective for Level 3.
    @Override
    public String getObjective() {
        return "Solve the puzzles in Left and Right to collect both engine parts, then use them in Middle.";
    }

    // Checks if the player has both engine parts needed to escape.
    @Override
    public boolean canComplete(Player player) {
        return player.hasItem("Engine Part - Left")
                && player.hasItem("Engine Part - Right");
    }
}
