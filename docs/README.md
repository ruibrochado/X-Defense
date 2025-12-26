# LDTS_t08-g02: X Defense

## Project Description

**X Defense** is a strategic tower defense game where you defend your base from consecutive waves of enemies. 

Depending on the selected map, enemies either follow a fixed route across the arena (Maps 1 and 2) or take a more unpredictable path (Map 3), which forces you to adapt your placements instead of relying on a single "best" setup. The game features four enemy types (Red, Blue, Green and Yellow), each with different speed, health and coin rewards, so each wave can require a different approach. You can build your defense using three tower types (Close-range, Long-range and AoE) and preview each tower´s attack range before placing it, making positioning a key part of success. By defeating enemies, you earn coins that can be spent to upgrade towers, improving attack speed and damage to handle stronger enemies and larger waves. 

Strategy comes from choosing the right tower types, placing them to maximize coverage under different path behaviors, and managing your coins efficiently as difficult increases across maps and waves. 

> This project was developed by *Gonçalo Pacheco* (*up202405159@fe.up.pt*), *Ricardo Alves* (*up202404099@fe.up.pt*) and *Rui Brochado* (*up202405335@fe.up.pt*) for LDTS 2025⁄26.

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

<div align="center">
  
![Image](https://github.com/user-attachments/assets/61548f45-b98f-44b9-aa32-b5129b0cdeb8)
  
![Image](https://github.com/user-attachments/assets/d5d7b860-2dd9-44fe-abfc-97f389153bf1)
  
![Image](https://github.com/user-attachments/assets/5980623f-99fd-4019-94cc-4e080873d969)
  
![Image](https://github.com/user-attachments/assets/059f3ffa-e45a-46a4-9ccb-8d6c326a9721)

</div>

## Code Design

### Structure

This project follows a layered structure that separates concerns between Model, Controller, Viewer, and States, with the main goal of keeping game logic independent from rendering and input details. The design choices were guided by keeping the codebase understandable and easy to change, limiting coupling between modules, and enabling incremental extension (new towers, enemies, maps, and menus) without rewriting core systems.

- **Model** contains the game rules and data (e.g.: GameSession, Arena, WaveManager, Tower, Enemy, MapModel). It is responsible for time-based updates (movement, spawns), economy (coins), and win/lose conditions.
- **Controller** encapsulates input-driven decisions and UI-related game actions without performing rendering. MapController manages tower placement preview, selection, upgrades, and user feedback messages, delegating actual game changes to GameSession.
- **Viewer** classes render the current state using a GUI abstraction (e.g.: MapViewer, TowerViewer, EnemyViewer, RangeOverlayViewer, HudViewer). This prevents model classes from depending on Lanterna and keeps drawing logic local and replaceable.

States represent the application flow (menus, gameplay, pause). Each state is responsible for coordinating the appropriate controllers and viewers for that screen.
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

The game is structured around multiple application states (menus, gameplay, pause, end screens), each with different behavior and input handling. To manage this complexity, the project applies the State pattern, where each game phase is represented by a concrete state class implementing a common interface.

All states implement a shared GameState interface, which defines methods such as render(), step(time), and keyPressed(action). Concrete states include, for example, MainMenuState, MapState (gameplay), PauseMenuState, GameOverMenuState, and LevelWonMenuState. Each state is responsible for handling its own input, updating logic relevant to that phase, and coordinating the appropriate controllers and viewers.

State transitions are managed centrally by the GameManager, which switches the active state in response to events (e.g., starting a wave, pausing the game, losing all base health, or completing a level). This design keeps state-specific behavior isolated and avoids large conditional blocks scattered throughout the code. While this pattern increases the number of classes, it results in a clearer and more maintainable control flow and makes it easier to add new screens or modes without affecting existing ones.

The current active state is stored and managed by the GameManager, which delegates update, render, and input handling to the active state.

<hr>

### Singleton Pattern

The project uses the Singleton pattern to manage global game coordination through the GameManager class. This class ensures that only one instance exists and acts as a central access point for the current game state, active map, and high-level transitions between states.

By using a Singleton, different parts of the system (states, controllers, and viewers) can consistently query or update the current state of the game without passing references through many layers. For example, when the player’s base health reaches zero, the GameManager triggers a transition from MapState to GameOverMenuState.

The main drawback of this approach is the introduction of implicit dependencies and reduced testability, since global access can make unit tests harder to isolate. However, given the scope of the project and the need for a single authoritative game flow controller, this trade-off was considered acceptable.

<hr>

### Strategy Pattern

Enemy behavior and tower attacks vary depending on their type, but share a common purpose. To avoid hardcoding conditional logic for each variation, the project applies the Strategy pattern to encapsulate interchangeable behaviors.

Attack behavior is defined through strategy interfaces (e.g., different attack strategies for close-range, long-range, and AoE towers), which are selected at runtime based on the tower type. Each strategy implements a common interface and defines how targets are selected and how damage is applied. This allows new attack behaviors to be added without modifying existing tower code.

Similarly, enemy movement and pathing can vary depending on the map, with different path strategies applied per level. Using the Strategy pattern keeps these algorithms independent from the entities that use them and supports extension without breaking existing logic.

For example, close-range, long-range, and AoE towers each use a different attack strategy implementing a common attack interface.

<hr>

### Factory Pattern

The project uses the Factory pattern to centralize the creation of complex objects such as towers and enemies. Instead of instantiating these objects directly throughout the codebase, creation logic is encapsulated in factory classes like TowerFactory and EnemyFactory.

Factories take parameters such as tower type or enemy type and return fully configured objects with the correct attributes and strategies attached. This reduces duplication, enforces consistency, and decouples object creation from usage. As a result, adding a new tower or enemy type usually requires changes only in the factory and related enums, without affecting gameplay or UI code.
<hr>

### Template Method

Some gameplay processes follow a fixed sequence of steps but allow variation in specific parts. The Template Method pattern is used to define this structure while letting subclasses customize individual steps.

For example, wave progression follows a consistent lifecycle (initialization, enemy spawning, update, completion check), but the details of each wave may vary depending on enemy composition or timing. The template defines the overall flow, while subclasses or overridden methods adjust the specifics.

This approach promotes code reuse and consistency, but requires careful design to avoid overly rigid class hierarchies.

In this project, wave management follows this approach, ensuring that all waves share the same lifecycle while allowing specific steps (such as enemy composition or spawn timing) to vary.

## Testing


## General Structure

<div align="center">

![Image](https://github.com/user-attachments/assets/2872478d-fc4a-447f-b6ef-0869970cab25)

</div>

## Self-Evaluation

- Gonçalo Pacheco: 34%
- Ricardo Alves: 33%
- Rui Brochado: 33%










