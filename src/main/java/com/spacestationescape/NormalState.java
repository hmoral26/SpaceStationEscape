
package com.spacestationescape;


/**
 * NormalState
 * Part of the State design pattern.
 * Represents Level 3, the final level of the game.
 * Checks whether the player has both engine parts
 * needed to complete the escape.
 *
 * @author Hugo Moral
 */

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
