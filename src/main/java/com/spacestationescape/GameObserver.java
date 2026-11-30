package com.spacestationescape;


/**
 * GameObserver (Interface)
 * Part of the Observer design pattern.
 * Defines the update() method that observers must implement.
 * Allows Station to notify observers when the game changes.
 *
 * @author Hudson Miller
 */


public interface GameObserver {
    void update();
}
