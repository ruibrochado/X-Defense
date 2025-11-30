# LDTS_t08-g02: X Defense

## Project Description

X Defense is a strategic tower defense game where you gather coins and upgrade your towers to block waves of enemies from reaching the end of the path.

> This project was developed by *Gonçalo Pacheco* (*up202405159@fe.up.pt*), *Ricardo Alves* (*up202404099@fe.up.pt*) and *Rui Brochado* (*up202405335@fe.up.pt*) for LDTS 2025⁄26.

## Implemented Features

- **Difficulty Progression** – The difficulty increases both between maps and within each map. Earlier maps (Map 1) are easier, while later maps (Map 3) feature tougher layouts and enemies. Inside each map, consecutive rounds become progressively harder as stronger enemies and larger waves are introduced.
- **Menus** - The game has a main menu, a pre-game menu explaining the main objective and the keys required to play), a pause menu, a options menu and a game over menu.

<div align="center">
  
![Image](https://github.com/user-attachments/assets/61548f45-b98f-44b9-aa32-b5129b0cdeb8)
  
![Image](https://github.com/user-attachments/assets/d5d7b860-2dd9-44fe-abfc-97f389153bf1)
  
![Image](https://github.com/user-attachments/assets/5980623f-99fd-4019-94cc-4e080873d969)
  
![Image](https://github.com/user-attachments/assets/059f3ffa-e45a-46a4-9ccb-8d6c326a9721)

</div>

## Planned Features

- **Coins** – The player earns coins by defeating enemies, with the amount depending on the type of enemy killed. Coins can be used to buy items in the shop and upgrade towers.
- **Sound** - The game features background music.
- **Tower Upgrade** - The player can spend coins to upgrade towers, increasing their power to deal with stronger enemies and larger waves.
  
<div align="center">
  
<img width="960" height="541" alt="Image" src="https://github.com/user-attachments/assets/7c168e33-cdff-4438-b94c-b240a13ff0aa" />

<img width="960" height="540" alt="Image" src="https://github.com/user-attachments/assets/705a8289-9997-425b-b1d7-a5d518bdf158" />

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





