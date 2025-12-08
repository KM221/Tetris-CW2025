# Tetris- Software Maintenance Project
## GitHub:https://github.com/KM221/Tetris-CW2025
**Student Name:** HUA,KUNMING
**Student ID:** 20706147

---

## 1. Compilation & Run Instructions

This project is built using **Maven** and **JavaFX**.

### Prerequisites
- JDK 21 or higher (Developed with JDK 23)
- Maven 3.x

### How to Run
Due to JavaFX module constraints in newer JDKs, a specific launcher class has been added to ensure smooth execution.

**Method: Using IntelliJ IDEA (Recommended)**
1. Open the project in IntelliJ IDEA.
2. Locate the file: `src/main/java/com/comp2042/Launcher.java`.
3. Right-click the file and select **"Run 'Launcher.main()'"**.

---

## 2. Implemented and Working Properly

The following features have been successfully implemented and are fully functional:

### Maintenance & Refactoring
* **MVC Architecture**: The codebase has been reorganized into `model`, `view`, and `controller` packages. This separation ensures that business logic (Model) is decoupled from the user interface (View) and input handling (Controller).
* **Factory Design Pattern**: Implemented `BrickFactory` to handle the instantiation of Tetrominoes. This replaces the inefficient list-based initialization in `RandomBrickGenerator`, adhering to the Open/Closed Principle.
* **Dependency Cleanup**: Removed the dependency on `java.awt.Point` within `SimpleBoard` (Model). It has been replaced with a lightweight internal `Point` class to prevent mixing AWT and JavaFX libraries.
* **Unit Testing**: Added `MatrixOperationsTest` using JUnit 5 to verify the correctness of the core collision detection logic (`intersect` method).

### New Features (Extensions)
* **Dynamic Leveling System**: The game features a progressive difficulty system.
    * **Rule**: The player levels up after clearing every **5 lines**.
    * **Effect**: As the level increases, the brick's falling speed increases (delay decreases by 100ms per level, capped at 100ms).
* **Ghost Block (Shadow)**: A visual guide (semi-transparent gray block) is rendered at the bottom of the board. It dynamically projects where the current piece will land, improving gameplay precision.
* **Pause Functionality**: Pressing the **'P'** key pauses and resumes the game. The game board dims visually to clearly indicate the paused state.
* **In-Game HUD**: Real-time **Score** and **Level** indicators have been added to the top of the game window to provide immediate feedback to the player.
* **Soft Drop Bonus**: Manually accelerating the brick drop (Down Key) awards extra points (1 point per cell), encouraging faster play.

---

## 3. Implemented but Not Working Properly

* **None**. All implemented features, including the Ghost Block rendering and Leveling system, have been tested and function as expected without known bugs.

---

## 4. Features Not Implemented

* **Music/Sound Effects**: Due to time constraints and prioritization of core gameplay mechanics (Ghost Block and Leveling), background music and sound effects were not included in this iteration.
* **High Score Persistence**: Saving high scores to a file was planned but omitted to focus on structural refactoring and the implementation of the Factory pattern.

---

## 5. New Java Classes

| Class | Location | Purpose |
| :--- | :--- | :--- |
| `Launcher` | `com.comp2042` | **Entry Point**. Serves as a wrapper to launch the application, bypassing JavaFX module path errors in newer JDKs. |
| `BrickFactory` | `com.comp2042.logic.bricks` | **Design Pattern**. A Factory class responsible for creating instances of `Brick` subclasses on demand. |
| `MatrixOperationsTest` | `src/test/java/...` | **Testing**. Contains JUnit 5 test cases to verify the collision detection algorithms in `MatrixOperations`. |

---

## 6. Modified Java Classes

| Class | Type | Key Changes & Rationale |
| :--- | :--- | :--- |
| `SimpleBoard` | Model | **Refactoring**: Replaced `java.awt.Point` with a custom inner class to remove unused AWT dependencies.<br>**Extension**: Added `getGhostY()` method to calculate the landing position for the Ghost Block feature. |
| `GuiController` | Controller | **Extension**: Implemented `togglePause()`, `setGameSpeed()` for difficulty adjustment, and logic to render the Ghost Block on the `displayMatrix`. Added key listener for 'P' (Pause). |
| `GameController` | Controller | **Extension**: Updated `onDownEvent` to trigger level-ups and speed changes based on cleared lines. Integrated `bindLevel` and `bindScore` for UI updates. |
| `Score` | Model | **Extension**: Added `level` property and `addLines()` method to encapsulate leveling logic (5 lines per level rule). |
| `RandomBrickGenerator` | Logic | **Refactoring**: Modified to use `BrickFactory` for creating bricks instead of pre-instantiating a list of all brick types, improving memory usage. |
| `ViewData` | Model | **Extension**: Updated the constructor and fields to carry `ghostYPosition` data from the Model to the View. |
| `Main` | Root | **Maintenance**: Adjusted the `Scene` dimensions (450x780) to accommodate larger brick sizes (`BRICK_SIZE = 30`) for better visibility. |

---

## 7. Unexpected Problems & Solutions

### 1. JavaFX Runtime Components Missing
* **Problem**: When trying to run `Main.java` directly in IntelliJ or via command line on JDK 23, the application failed to start with the error: *"Error: JavaFX runtime components are missing, and are required to run this application"*.
* **Solution**: I created a separate `Launcher` class that contains a `main` method calling `Main.main()`. This technique tricks the JVM into loading the JavaFX classes correctly from the classpath without requiring complex module-info configurations.

### 2. Ghost Block Rendering Issues
* **Problem**: Initially, I attempted to render the Ghost Block inside the `brickPanel` (the small grid that moves with the active piece). However, this caused the ghost block to disappear when the distance between the active piece and the bottom of the board exceeded the panel's size (4x4).
* **Solution**: I refactored the rendering logic in `GuiController`. Instead of drawing on the `brickPanel`, I implemented logic to draw the ghost block directly onto the global `displayMatrix` (the background grid), ensuring it is always visible regardless of the drop distance.

### 3. Opacity Persistence Bug
* **Problem**: After a real block landed on a position that was previously occupied by a semi-transparent Ghost Block, the new solid block would incorrectly retain the `0.3` opacity, making it look dark.
* **Solution**: I modified the `setRectangleData` method in `GuiController` to explicitly reset the opacity to `1.0` whenever a solid block is rendered, ensuring visual consistency.
