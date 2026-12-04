
package com.spacestationescape;

import java.util.ArrayList;
import java.util.List;

/**
 * Station
 * Main class responsible for controlling the game.
 * Manages the levels, rooms, player actions, items,
 * puzzles, and game completion.
 *
 * Uses the State pattern to check level requirements
 * and Factory Method to create rooms.
 * Acts as the subject in the Observer pattern,
 * notifying observers whenever the game changes.
 *
 * @author Hugo and Hudson
 */
public class Station {

    // Stores the opening story displayed when the game starts.
    private static final String OPENING_STORY =
            "WELCOME TO SPACE STATION ESCAPE!\n\n"
                    + "You wake up alone on a damaged space station.\n\n"
                    + "A message appears on a nearby monitor:\n"
                    + "\"NASA left you here to prove your abilities. "
                    + "Repair the systems and reach the escape pod "
                    + "to earn your ticket to the Moon.\"\n\n"
                    + "Your first mission: Find the Fuse and repair "
                    + "the emergency door.";

    // Stores the current level and station state.
    private int currentLevel;
    private StationState currentState;

    // Stores the player and the three rooms in the current level.
    private Player player;
    private Room leftRoom;
    private Room middleRoom;
    private Room rightRoom;

    // Tracks whether the player has escaped.
    private boolean finished;

    // Stores the last message shown to the player.
    private String lastMessage;

    // Stores the observers that need to be updated.
    private final List<GameObserver> observers;

    // Start at Level 1 and prepare the opening story.
    public Station() {
        observers = new ArrayList<>();
        finished = false;
        loadLevel(1);

        // Display the opening story when the game starts.
        lastMessage = OPENING_STORY;
    }

    /**
     * SUPER HUDSON COMMENT x3
     * Sneaking in to add a getter for player to be used in GameScreenObserver
     * @return
     */

    // Returns the player so the screen can access room and inventory data.
    public Player getPlayer() {
        return player;
    }

    // Checks if the player can complete the current repair.
    public boolean canUseItems() {
        return !finished
                && player.getCurrentRoom() == middleRoom
                && currentState.canComplete(player);
    }


    // Level setup: select the State and create three rooms for this level.
    public void loadLevel(int level) {

        // Our game only has three levels.
        if (level < 1 || level > 3) {
            throw new IllegalArgumentException("Invalid level: " + level);
        }

        currentLevel = level;
        finished = false;

        // Active State: choose the rules for Level 1, 2, or 3.
        if (level == 1) {
            currentState = new CriticalState();
        } else if (level == 2) {
            currentState = new LowPowerState();
        } else {
            currentState = new NormalState();
        }

        // Room creation: factories build the three rooms once per level.
        RoomFactory leftFactory = new LeftRoomFactory();
        RoomFactory middleFactory = new MiddleRoomFactory();
        RoomFactory rightFactory = new RightRoomFactory();

        leftRoom = leftFactory.createRoom(level);
        middleRoom = middleFactory.createRoom(level);
        rightRoom = rightFactory.createRoom(level);

        // Player position: keep the same player and start each level in Middle.
        if (player == null) {
            player = new Player(middleRoom);
        } else {
            player.setCurrentRoom(middleRoom);
        }

        lastMessage = "Level " + level + " started.";
    }

    // Room movement: allow travel only between connected rooms. (left - middle - right)
    public void moveToRoom(String destination) {

        // Ignore actions after the player has escaped.
        if (finished) {
            return;
        }

        Room nextRoom = null;

        // Use an existing room instead of making a new room on every move.
        if ("Left".equals(destination)) {
            nextRoom = leftRoom;
        } else if ("Middle".equals(destination)) {
            nextRoom = middleRoom;
        } else if ("Right".equals(destination)) {
            nextRoom = rightRoom;
        }

        // Get the room the player is currently visiting.
        Room currentRoom = player.getCurrentRoom();

        // Check whether the destination is valid.
        if (nextRoom == null) {
            lastMessage = "That room does not exist.";
        }

        // Prevent moving to the same room again.
        else if (currentRoom == nextRoom) {
            lastMessage = "You are already in the "
                    + destination + " room.";
        }

        // Side-room movement: Left and Right are connected through Middle only. ( left - middle - right)
        else if (currentRoom != middleRoom
                && nextRoom != middleRoom) {

            lastMessage = "You must return to the Middle room "
                    + "before entering the other side room.";
        }

        // Change the current room only when the move is allowed.
        else {
            player.setCurrentRoom(nextRoom);

            lastMessage = "You moved to the "
                    + destination + " room.";
        }

        // Notify the Observer so the screen updates.
        // This also happens when movement is not allowed.
        notifyObservers();
    }

    // Room search: collect an item or tell the player about a puzzle.
    public void searchRoom() {

        if (finished) {
            return;
        }

        Room room = player.getCurrentRoom();
        List<Item> items = room.getItems();

        // Picking up an item: remove it from the room and add it to inventory.
        if (!items.isEmpty()) {
            Item item = items.remove(0);
            player.addItem(item);

            lastMessage = "Found: " + item.getName() + ".";
        }

        // Puzzle room: a search reveals that a puzzle still needs solving.
        else if (room.getPuzzle() != null
                && !room.getPuzzle().isSolved()) {

            lastMessage = "There is a puzzle here. "
                    + "Select an answer and click Solve Puzzle.";
        }

        // Empty room: searching again cannot recreate a collected item.
        else {
            lastMessage = "Nothing left to collect.";
        }

        notifyObservers();
    }

    // Item use and level progression: complete the current repair in Middle.
    public void useItems() {

        if (finished) {
            return;
        }

        // Repairs must be completed in the Middle room.
        if (player.getCurrentRoom() != middleRoom) {
            lastMessage = "You must return to Middle to use the items.";
        }

        // The active State checks the inventory for this level's requirements.
        else if (!currentState.canComplete(player)) {
            lastMessage = "You do not have all the required items yet.";
        }

        // Level 1: consume the Fuse, then load Level 2.
        else if (currentLevel == 1) {
            player.removeItem("Fuse");
            loadLevel(2);

            lastMessage = "You repaired the emergency door! "
                    + "Level 2 has started.";
        }

        // Level 2: consume both oxygen tanks, then load Level 3.
        else if (currentLevel == 2) {
            player.removeItem("Oxygen Tank - Left");
            player.removeItem("Oxygen Tank - Right");
            loadLevel(3);

            lastMessage = "You repaired the oxygen system! "
                    + "Level 3 has started.";
        }

        // Level 3: consume both engine parts and finish the game.
        else if (currentLevel == 3) {
            player.removeItem("Engine Part - Left");
            player.removeItem("Engine Part - Right");

            finished = true;

            // Display the final message after the player escapes.
            lastMessage = "CONGRATULATIONS!\n\n"
                    + "You have proven your abilities and completed "
                    + "Space Station Escape!\n\n"
                    + "You repaired the station's systems and reached "
                    + "the escape pod.\n\n"
                    + "NASA has granted you your ticket to the Moon!\n\n"
                    + "MISSION COMPLETE - YOU WIN!";
        }

        notifyObservers();
    }

    // Puzzle solving: check the answer and award the correct engine part.
    public void solvePuzzle(String answer) {

        if (finished) {
            return;
        }

        Room room = player.getCurrentRoom();
        Puzzle puzzle = room.getPuzzle();

        // Make sure the room contains a puzzle.
        if (puzzle == null) {
            lastMessage = "There is no puzzle in this room.";
        }

        // Prevent solving the same puzzle more than once.
        else if (puzzle.isSolved()) {
            lastMessage = "You already solved this puzzle.";
        }

        // Make sure the player selected an answer.
        else if (answer == null || answer.isBlank()) {
            lastMessage = "Select an answer first.";
        }

        // Puzzle.trySolve() checks the answer and marks the puzzle solved.
        else if (puzzle.trySolve(answer)) {

            // Give an engine part based on which side room has the puzzle.
            if (currentLevel == 3 && room == leftRoom) {
                player.addItem(new Item("Engine Part - Left"));
                lastMessage = "Correct! You collected Engine Part - Left.";
            } else if (currentLevel == 3 && room == rightRoom) {
                player.addItem(new Item("Engine Part - Right"));
                lastMessage = "Correct! You collected Engine Part - Right.";
            } else {
                lastMessage = "Correct answer!";
            }

        } else {
            lastMessage = "Incorrect answer. Try again.";
        }

        notifyObservers();
    }

    // Screen text: combine the level, room, inventory, puzzle, and last message.
    public String getScreenText() {

        // Victory screen: show the final message instead of the normal room view.
        if (finished) {
            return lastMessage;
        }

        StringBuilder text = new StringBuilder();

        // Show the opening story before the Level 1 information.
        if (OPENING_STORY.equals(lastMessage)) {
            text.append(OPENING_STORY).append("\n\n");
            text.append("------------------------------\n\n");
        }

        // Display the level, station condition, and objective.
        text.append("Level: ").append(currentLevel).append("\n");
        text.append("Station Status: ")
                .append(currentState.getName()).append("\n");
        text.append("Objective: ")
                .append(currentState.getObjective()).append("\n\n");

        // Display the current room and its description.
        Room room = player.getCurrentRoom();

        text.append("Current Room: ")
                .append(room.getName()).append("\n");
        text.append(room.getDescription()).append("\n\n");

        // Room items: this list gets smaller when the player collects an item.
        text.append("Room Items: ");

        List<Item> remainingItems = room.getItems();

        if (remainingItems.isEmpty()) {
            text.append("None");
        } else {
            for (int i = 0; i < remainingItems.size(); i++) {

                if (i > 0) {
                    text.append(", ");
                }

                text.append(remainingItems.get(i).getName());
            }
        }

        text.append("\n\n");

        // Inventory: display all items currently held by the player.
        text.append("Inventory: ");

        List<Item> inventory = player.getInventory();

        if (inventory.isEmpty()) {
            text.append("Empty");
        } else {
            for (int i = 0; i < inventory.size(); i++) {

                if (i > 0) {
                    text.append(", ");
                }

                text.append(inventory.get(i).getName());
            }
        }

        text.append("\n\n");

        // Puzzle text: show the question only when the puzzle is available.
        Puzzle puzzle = getCurrentPuzzle();

        if (puzzle != null) {
            text.append("Puzzle: ")
                    .append(puzzle.getQuestion()).append("\n\n");
        }

        // Display the most recent action, except the opening story
        // because it was already displayed at the top.
        if (!OPENING_STORY.equals(lastMessage)) {
            text.append(lastMessage);
        }

        return text.toString();
    }

    // Puzzle availability: only unsolved Level 3 puzzles can be answered.
    public Puzzle getCurrentPuzzle() {

        if (currentLevel != 3 || finished) {
            return null;
        }

        Puzzle puzzle = player.getCurrentRoom().getPuzzle();

        if (puzzle != null && !puzzle.isSolved()) {
            return puzzle;
        }

        return null;
    }

    // Returns the current station condition.
    public String getStateName() {
        return currentState.getName();
    }

    // Returns the current level number.
    public int getCurrentLevel() {
        return currentLevel;
    }

    // Returns true when the player has won.
    public boolean isFinished() {
        return finished;
    }

    // Observer registration: keep track of the screen that needs updates.
    public void addObserver(GameObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    // Screen refresh: notify the Observer after the game data changes.
    public void notifyObservers() {
        for (GameObserver observer : observers) {
            observer.update();
        }
    }
}
