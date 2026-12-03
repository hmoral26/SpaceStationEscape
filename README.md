
# Space Station Escape

## About the Game

Space Station Escape is a JavaFX adventure game created for our Object-Oriented Design course.

The player wakes up alone on a damaged space station. NASA has left a challenge: repair the station's systems, reach the escape pod, and earn a ticket to the Moon.

## Gameplay

The game contains three levels:

- Level 1: Find a fuse and repair the emergency door.
- Level 2: Collect two oxygen tanks and repair the oxygen system.
- Level 3: Solve two puzzles, collect engine parts, and escape the station.

Each level contains three rooms: Left, Middle, and Right.

## Design Patterns

The project demonstrates four design patterns:

- **State:** Manages the different levels and their completion requirements.
- **Factory Method:** Creates the rooms for each level.
- **Command:** Handles player actions such as moving, searching, using items, and solving puzzles.
- **Observer:** Updates the JavaFX interface when the game changes.

## ## Requirements

- Java 21
- JavaFX 21.0.2
- Maven
- IntelliJ IDEA

## How to Run

1. Open the project in IntelliJ IDEA.
2. Load the Maven project.
3. Open the Maven tool window.
4. Run Lifecycle → compile.
5. Run Plugins → javafx → javafx:run.

## Project Features

- Three levels with different objectives
- Item collection and inventory management
- Multiple-choice puzzles
- JavaFX graphical interface
- Four object-oriented design patterns
- Win condition and final congratulations message
