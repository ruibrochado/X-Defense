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

(to do)

<div align="center">
<img width="1920" height="1080" alt="Image" src="https://github.com/user-attachments/assets/14421761-87b1-4081-8a41-f364fcb5f676" />
</div>

### Problems / Features of using Design Patterns

State Pattern

The project needed a way to manage our game phases in a better and organized way. To address this, we chose implement the State pattern, where each phase is represented by a state object that knows how to handle input, update the game, and transition to the next state.

State organizes game behavior into well-defined phases, making it easier to add new modes. On the other hand, it requires creating more classes and maintaining a consistent state machine, which slightly increases the structural complexity of the project.

Singleton Pattern

We also needed a class responsible for controlling the overall state of the game. To solve this, we chose implement Singleton pattern in a GameManager, which keeps this shared state and acts as a single source of truth for the rest of the system.

Singleton simplifies access to global state and makes it easier to coordinate different systems (for example, when health reaches zero, the GameManager can trigger a transition to GameOverState). However, it introduces implicit dependencies across the codebase and makes unit testing harder.

Strategy Pattern

(to do)

Factory Pattern

(to do)

Template Method

(to do)

## Testing
## General Structure

<div align="center">

![Image](https://github.com/user-attachments/assets/2872478d-fc4a-447f-b6ef-0869970cab25)

</div>

## Self-Evaluation

- Gonçalo Pacheco: 34%
- Ricardo Alves: 33%
- Rui Brochado: 33%








