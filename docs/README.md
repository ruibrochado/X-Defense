# LDTS_t08-g02: X Defense

## PROJECT DESCRIPTION

X Defense is a strategic tower defense game where you gather coins and upgrade your towers to block waves of enemies from reaching the end of the path.

> This project was developed by *Gonçalo Pacheco* (*up2024*), *Ricardo Alves* (*up2024*) and *Rui Brochado* (*up202405335*) for LDTS 2025⁄26.

## IMPLEMENTED FEATURES

- **Difficulty Progression** – The difficulty increases both between maps and within each map. Earlier maps (Map 1) are easier, while later maps (Map 3) feature tougher layouts and enemies. Inside each map, consecutive rounds become progressively harder as stronger enemies and larger waves are introduced.
- **Menus** - the game has a main menu, a pre-game menu explaining the main objective and the keys required to play), a pause menu, a options menu and a game over menu.

<div align="center">
  
![Image](https://github.com/user-attachments/assets/61548f45-b98f-44b9-aa32-b5129b0cdeb8)
  
![Image](https://github.com/user-attachments/assets/d5d7b860-2dd9-44fe-abfc-97f389153bf1)
  
![Image](https://github.com/user-attachments/assets/5980623f-99fd-4019-94cc-4e080873d969)
  
![Image](https://github.com/user-attachments/assets/059f3ffa-e45a-46a4-9ccb-8d6c326a9721)

</div>

## PLANNED FEATURES

- **Coins** – The player earns coins by defeating enemies, with the amount depending on the type of enemy killed. Coins can be used to buy items in the shop and upgrade towers.
- **Sound** - the game features background music.
- **Tower Upgrade** - The player can spend coins to upgrade towers, increasing their power to deal with stronger enemies and larger waves.
  
<div align="center">
  
<img width="960" height="541" alt="Image" src="https://github.com/user-attachments/assets/7c168e33-cdff-4438-b94c-b240a13ff0aa" />

<img width="960" height="540" alt="Image" src="https://github.com/user-attachments/assets/705a8289-9997-425b-b1d7-a5d518bdf158" />

</div>

## DESIGN

> This section should be organized in different subsections, each describing a different design problem that you had to solve during the project. Each subsection should be organized in four different parts:

- **Problem in Context.** The description of the design context and the concrete problem that motivated the instantiation of the pattern. Someone else other than the original developer should be able to read and understand all the motivations for the decisions made. When refering to the implementation before the pattern was applied, don’t forget to [link to the relevant lines of code](https://help.github.com/en/articles/creating-a-permanent-link-to-a-code-snippet) in the appropriate version.
- **The Pattern.** Identify the design pattern to be applied, why it was selected and how it is a good fit considering the existing design context and the problem at hand.
- **Implementation.** Show how the pattern roles, operations and associations were mapped to the concrete design classes. Illustrate it with a UML class diagram, and refer to the corresponding source code with links to the relevant lines (these should be [relative links](https://help.github.com/en/articles/about-readmes#relative-links-and-image-paths-in-readme-files). When doing this, always point to the latest version of the code.
- **Consequences.** Benefits and liabilities of the design after the pattern instantiation, eventually comparing these consequences with those of alternative solutions.

**Example of one of such subsections**:

------

#### THE JUMP ACTION OF THE KANGAROOBOY SHOULD BEHAVE DIFFERENTLY DEPENDING ON ITS STATE

**Problem in Context**

There was a lot of scattered conditional logic when deciding how the KangarooBoy should behave when jumping, as the jumps should be different depending on the items that came to his possession during the game (an helix will alow him to fly, driking a potion will allow him to jump double the height, etc.). This is a violation of the **Single Responsability Principle**. We could concentrate all the conditional logic in the same method to circumscribe the issue to that one method but the **Single Responsability Principle** would still be violated.

**The Pattern**

We have applied the **State** pattern. This pattern allows you to represent different states with different subclasses. We can switch to a different state of the application by switching to another implementation (i.e., another subclass). This pattern allowed to address the identified problems because […].

**Implementation**

The following figure shows how the pattern’s roles were mapped to the application classes.

![img](https://www.fe.up.pt/~arestivo/page/img/examples/lpoo/state.svg)

These classes can be found in the following files:

- [Character](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/Character.java)
- [JumpAbilityState](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/JumpAbilityState.java)
- [DoubleJumpState](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/DoubleJumpState.java)
- [HelicopterState](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/HelicopterState.java)
- [IncreasedGravityState](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/IncreasedGravityState.java)

**Consequences**

The use of the State Pattern in the current design allows the following benefits:

- The several states that represent the character’s hability to jump become explicit in the code, instead of relying on a series of flags.
- We don’t need to have a long set of conditional if or switch statements associated with the various states; instead, polimorphism is used to activate the right behavior.
- There are now more classes and instances to manage, but still in a reasonable number.

Design patterns that will be implemented soon:
- Strategy
- Factory Method
- Observer
- Composite
- Decorator

## SELF-EVALUATION

- Gonçalo Pacheco: 34%
- Ricardo Alves: 33%
- Rui Brochado: 33%





