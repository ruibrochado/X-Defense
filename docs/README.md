# LDTS_t08-g02: X Defense

## Project Description

X Defense is a strategic tower defense game where you gather coins and upgrade your towers to block waves of enemies from reaching the end of the path.

> This project was developed by *Gonçalo Pacheco* (*up202405159@fe.up.pt*), *Ricardo Alves* (*up202404099@fe.up.pt*) and *Rui Brochado* (*up202405335@fe.up.pt*) for LDTS 2025⁄26.

## Implemented Features

- **Towers** - Choose from three tower types (close-range, long-range, and AoE). Place them strategically to cover the path and counter different enemy waves.
- **Tower Upgrades** - The player can spend coins to upgrade towers (attack speed and damage), increasing their power to deal with stronger enemies.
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

## Problems / Features and Chosen Patterns

The project needed a way to manage our game phases in a better and organized way. To address this, we chose implement the State pattern, where each phase is represented by a state object that knows how to handle input, update the game, and transition to the next state.

We also needed a class responsible for controlling the overall state of the game. To solve this, we chose implement Singleton pattern in a GameManager, which keeps this shared state and acts as a single source of truth for the rest of the system.

## Consequences of following these Patterns

State organizes game behavior into well-defined phases, making it easier to add new modes. On the other hand, it requires creating more classes and maintaining a consistent state machine, which slightly increases the structural complexity of the project.

Singleton simplifies access to global state and makes it easier to coordinate different systems (for example, when health reaches zero, the GameManager can trigger a transition to GameOverState). However, it introduces implicit dependencies across the codebase and makes unit testing harder.

Design patterns that will be implemented soon:
- Strategy
- Factory Method
- Observer (half implemented)
- Composite
- Decorator

## General Structure

<div align="center">

![Image](https://github.com/user-attachments/assets/2872478d-fc4a-447f-b6ef-0869970cab25)

</div>

## Self-Evaluation

- Gonçalo Pacheco: 34%
- Ricardo Alves: 33%
- Rui Brochado: 33%






