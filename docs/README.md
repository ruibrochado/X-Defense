# LDTS_t08-g02: X Defense

## Project Description

**X Defense** is a strategic tower defense game where you defend your base from consecutive waves of enemies. 

Depending on the selected map, enemies either follow a fixed route across the arena (Maps 1 and 2) or take a more unpredictable path (Map 3), which forces you to adapt your placements instead of relying on a single "best" setup. The game features four enemy types (Red, Blue, Green and Yellow), each with different speed, health and coin rewards, so each wave can require a different approach. You can build your defense using three tower types (Close-range, Long-range and AoE) and preview each tower´s attack range before placing it, making positioning a key part of success. By defeating enemies, you earn coins that can be spent to upgrade towers, improving attack speed and damage to handle stronger enemies and larger waves. 

Strategy comes from choosing the right tower types, placing them to maximize coverage under different path behaviors, and managing your coins efficiently as difficult increases across maps and waves. 

> This project was developed by *Gonçalo Pacheco* (*up202405159@fe.up.pt*), *Ricardo Alves* (*up202404099@fe.up.pt*) and *Rui Brochado* (*up202405335@fe.up.pt*) for LDTS 2025⁄26.

To see more images [here](/docs/moreImages.md)

## Implemented Features

- **Towers** - Choose from three tower types (Close-range, Long-range, and AoE). Place them strategically to cover the path and counter different enemy waves.
- **Tower Upgrades** - The player can spend coins to upgrade towers (Attack speed and Damage), increasing their power to deal with stronger enemies.
- **Enemies** — The game features four enemy types (Red, Blue, Green, and Yellow). Each type has different speed, health, and coin reward values, making waves more challenging.
- **Coins** – The player earns coins by defeating enemies, with the amount depending on the type of enemy killed. Coins can be used to buy items in the shop and upgrade towers.
- **Waves** — The game is played in consecutive waves of enemies. Each new wave becomes progressively harder, introducing stronger enemies and increasing the overall challenge. The player must prepare and manage resources carefully between waves.
- **Difficulty Progression** – The difficulty increases both between maps and within each map. Earlier maps (Map 1) are easier, while later maps (Map 3) feature tougher layouts and enemies. Inside each map, consecutive rounds become progressively harder as stronger enemies and larger waves are introduced.
- **Menus** - The game has a main menu, a pre-game menu explaining the main objective and the required controls, a choose-map menu, a pause menu, an options menu where you can change the music´s volume, a level-complete menu, a game-over menu and a game-completed menu.
- **Sound** - The game features background music.
- **Mouse Controls** — The mouse is used to interact with the game. Click to preview a tower’s range, click again on the same tile to place it, select towers to upgrade them, and use on-screen buttons (such as the Start button to begin the wave) to control the game flow.

## Code Design

### Structure

This project follows a layered structure that separates concerns between Model, Controller, Viewer, and States, with the main goal of keeping game logic independent from rendering and input details. The design choices were guided by keeping the codebase understandable and easy to change, limiting coupling between modules, and enabling incremental extension (new towers, enemies, maps, and menus) without rewriting core systems.

- **Model** contains the game rules and data (e.g.: GameSession, Arena, WaveManager, Tower, Enemy, MapModel). It is responsible for time-based updates (movement, spawns), economy (coins), and win/lose conditions.
- **Controller** encapsulates input-driven decisions and UI-related game actions without performing rendering. MapController manages tower placement preview, selection, upgrades, and user feedback messages, delegating actual game changes to GameSession.
- **Viewer** classes render the current state using a GUI abstraction (e.g.: MapViewer, TowerViewer, EnemyViewer, RangeOverlayViewer, HudViewer). This prevents model classes from depending on Lanterna and keeps drawing logic local and replaceable.
- **States** represent the application flow (menus, gameplay, pause). Each state is responsible for coordinating the appropriate controllers and viewers for that screen.
This separation reduces accidental dependencies and makes changes safer: for example, adding a new tower attack strategy affects the model/strategy layer without impacting menu code or rendering.

Consequences of using this pattern:

- **Separation of concerns and SOLID** — The layered design reinforces SRP by clearly separating game rules (Model), input-driven decisions (Controllers), and rendering (Viewers), improving maintainability and making the system easier to extend, test, and debug.
- **Lower coupling and clearer responsibilities** — Each module has a well-defined role, which reduces hidden dependencies, makes the code easier to reason about, and prevents changes in one layer from unintentionally affecting others.
- **Easier maintenance and safer refactors** — UI or rendering changes (e.g., swapping Lanterna, changing HUD layout, adding overlays) can be done mostly in the Viewer layer without touching core gameplay logic.
- **Improved testability and reliability** — Because the Model is independent from rendering and input frameworks, core mechanics (economy, waves, upgrades, win/lose conditions) can be unit-tested in isolation, improving correctness and long-term reliability.

<div align="center">
<img width="1920" height="1080" alt="Image" src="https://github.com/user-attachments/assets/14421761-87b1-4081-8a41-f364fcb5f676" />
</div>

<hr>

### State Pattern

The game is structured around multiple application states (menus and gameplay), each with different behavior and input handling. To manage this complexity, the project applies the State pattern, where each game phase is represented by a concrete state class implementing a common interface.

All states implement a shared GameState interface, which defines methods such as render(), step(time), and keyPressed(action). Concrete states include, for example, MainMenuState, MapState (gameplay), PauseMenuState, GameOverMenuState, and LevelWonMenuState. Each state is responsible for handling its own input, updating logic relevant to that phase, and coordinating the appropriate controllers and viewers.

State transitions are managed centrally by the GameManager, which switches the active state in response to events (e.g., starting a wave, pausing the game, losing all base health, or completing a level). This avoids large conditional blocks and keeps state-specific behavior isolated.

Consequences of using this pattern:

- **Clearer control flow** — Each game phase has well-defined behavior, improving readability and maintainability.
- **Ease of extension** — New menus or game modes can be added by introducing new states without modifying existing ones.
- **Increased number of classes** — The pattern introduces many small classes, which can increase structural overhead and require careful organization to avoid fragmentation.

<hr>

### Singleton Pattern

The project uses the Singleton pattern to manage global game coordination through the GameManager class. This class ensures that only one instance exists and acts as a central access point for the current game state, active map, and high-level transitions between states.

Using a Singleton allows states, controllers, and viewers to consistently query or update the global game flow without passing references through many layers. For example, when the player’s base health reaches zero, the GameManager triggers the transition from MapState to GameOverMenuState.

Consequences of using this pattern:

- **Simplified global access** — Centralized control avoids excessive parameter passing and simplifies state transitions.
- **Clear ownership of game flow** — Ensures a single authoritative source for managing states and progression.
- **Risk of hidden coupling** — Overuse can lead to tight coupling between unrelated components if not carefully controlled.

<hr>

### Strategy Pattern

Enemy behavior and tower attack logic vary depending on type, but share a common purpose. To avoid hardcoded conditional logic, the project applies the Strategy pattern to encapsulate interchangeable behaviors behind common interfaces.

Tower attack behavior is defined through attack strategy interfaces, with concrete strategies for close-range, long-range, and area-of-effect towers. These strategies are selected at runtime based on the tower type. Similarly, enemy movement and pathing vary by map, with different path strategies applied per level.

This design allows new behaviors to be introduced without modifying existing tower or enemy classes, keeping algorithms decoupled from the entities that use them.

Consequences of using this pattern:

- **High flexibility and extensibility** — New behaviors can be added with minimal impact on existing code.
- **Improved adherence to the Open/Closed Principle** — Existing classes remain unchanged when new strategies are added.
- **Increased class count and indirection** — The pattern introduces additional classes and interfaces, which can make the system harder to navigate if not well documented.

<hr>

### Factory Pattern

The project uses the Factory pattern to centralize the creation of complex objects such as towers and enemies. Instead of instantiating these objects directly throughout the codebase, creation logic is encapsulated in factory classes like TowerFactory and EnemyFactory.

Factories receive parameters such as tower or enemy type and return fully configured objects with the correct attributes and strategies attached. This enforces consistency, reduces duplication, and decouples object creation from object usage.

Consequences of using this pattern:

- **Centralized and consistent object creation** — Prevents configuration errors and duplicated setup logic.
- **Reduced coupling** — Client code depends on abstractions rather than concrete implementations.
- **Risk of oversized factories** — If not controlled, factories can grow too large and accumulate too much responsibility.

<hr>

### Template Method

Some gameplay processes follow a fixed sequence of steps but allow variation in specific parts. The Template Method pattern is used to define this structure while letting subclasses customize individual steps.
Wave progression follows a consistent lifecycle (initialization, enemy spawning, update, completion check), while allowing variations in enemy composition or spawn timing. The template defines the overall algorithm, and subclasses or overridden methods adjust the details.

Consequences of using this pattern:

- **Code reuse and consistency** — Ensures that all waves follow the same lifecycle, reducing duplication.
- **Controlled variation** — Allows customization without altering the overall algorithm structure.
- **Reduced flexibility** — The fixed algorithm structure can become restrictive if future requirements demand different execution orders.

## Code Smells

After a careful re-analysis of the final codebase, we identified a small number of code smells that reflect trade-offs made during development and time constraints. While the overall architecture follows a clear separation of concerns, the following aspects could be improved with additional refactoring time:

### God Class (GameManager)

The GameManager class concentrates several responsibilities related to application flow control, including state transitions, input delegation, and global coordination of the game loop. This centralization makes the class harder to extend and reason about, as changes to input handling or state activation logic tend to impact the same class. 

**Possible solution:** introducing a more explicit state interface (e.g., exposing input listeners polymorphically) and reducing the need for type checks inside the manager.

### Mixed UI and Game Logic in Controllers

The MapController is responsible not only for translating user input into game actions (such as tower placement and upgrades), but also for managing user-facing feedback, including UI messages and time-based visual effects (e.g., invalid placement flashes). This leads to a controller that mixes decision logic with presentation concerns, increasing coupling between the controller and the UI. 

**Possible solution:** separate UI feedback into a dedicated model or event-based mechanism, allowing the controller to remain focused solely on gameplay decisions.

### Hardcoded Game Configuration (Waves and Maps)

Several core gameplay parameters are hardcoded directly into the codebase, particularly in WaveManager, where enemy compositions, spawn intervals, and wave structures are defined using fixed values and conditional logic per map. While acceptable for a limited-scope project, this reduces flexibility and makes balancing changes more error-prone. 

**Possible solution:** create a data-driven approach (e.g., external configuration files or dedicated configuration classes) would improve maintainability and scalability without altering core game logic.

## Testing

This project was validated with automated tests and coverage analysis to ensure correctness and to quantify how much of the codebase is exercised by the test suite. The testing work focuses mainly on unit tests over the core game logic (Model) and the decision layer (Controllers), while also including tests over state flow and selected viewer/GUI behaviors when feasible.

### [Test Coverage Report](docs/reports/coverage/index.html)

<div align="center">

![JaCoCo Coverage Report](docs/images/TestCoverage.png)

</div>

### [Test Mutation Report](docs/reports/pitest/index.html)

<div align="center">

![PIT Mutation Report](docs/images/TestMutation.png)

</div>


## General Structure

### High-Level Architecture UML

<div align="center">

![Image](images/XDefenseUML_HIGHLEVEL.png)

</div>

#### UML Color Legend

**Red — Core Model (Domain Logic)**
Represents the core game entities and rules, such as towers, enemies, waves, arena, map model, positions, and game session. These classes encapsulate gameplay logic and are independent from rendering and input frameworks.

**Pink — Strategy Pattern (Behavioral Logic)**
Represents strategy interfaces and concrete strategy implementations, such as tower attack strategies and pathfinding strategies. These classes encapsulate interchangeable algorithms and behaviors selected at runtime.

**Yellow — Enumerations (Configuration & Types)**
Represents enums used to define fixed sets of values, such as enemy types, tower types, upgrade types, and map identifiers.

**Green — State Pattern (Application Flow)**
Represents application states and state-related classes (menus, gameplay, pause, win/lose screens). Each state controls behavior, input handling, and screen coordination for a specific phase of the game.

**Purple — Controllers**
Represents controller classes responsible for translating user input into game actions and coordinating interactions between the UI and the game model, without performing rendering.

**Blue — Viewers / GUI Layer**
Represents rendering and UI-related classes, including GUI abstractions and viewer classes responsible for drawing the game state on screen.

**Gray — Routing**
Represents auxiliary infrastructure components, such as routing logic.

Patterns that are properties of a class (Singleton) or method structure (Template Method) are annotated using UML stereotypes (<< Singleton >> and << template >>) instead of a dedicated color.

### Detailed Class UML Diagram

<div align="center">

![Detailed Class UML Diagram](docs/images/DetailedClassUMLDiagram.png)

</div>

## Self-Evaluation

- Gonçalo Pacheco: 34%
- Ricardo Alves: 33%
- Rui Brochado: 33%

<div align="center">
  <img width="1155" height="25" alt="Image" src="https://github.com/user-attachments/assets/b54d44ce-4add-4102-8e65-1cd1d0909b51" />
</div>

















