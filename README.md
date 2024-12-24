## LDTS_T04_G04 - SPACE INVADERS REBORN

Space Invaders Reborn is a retro-style arcade shooter where players control a spaceship that can shoot bullets. The player must destroy enemies to get points and dodge enemy bullets to survive as long as possible. The goal is to get as much points as possible. The game features dynamic enemy patterns and a simple but intuitive GUI.

This project was developed by *Duarte Bragança* (up202306024@fe.up.pt), *João Martins* (up202207341@fe.up.pt) and *Tomás Freire* (up202306202@fe.up.pt) for LDTS 2024-25.

### Implemented Features

 - **Game States** - The game transitions between different states: the **Main Menu**, **Gameplay**, and **Game Over** screens.
 - **Player Movement** -  The player’s ship can move horizontally across the screen using the arrow keys.
 - **Shooting Bullets** - The player can shoot bullets by pressing the space bar, enabling them to attack enemies.
 - **Monsters** - Monsters move horizontally approaching the player and shooting bullets.
 - **Collision Detection** - Bullets collide with enemies, obstacles, and each other.
 - **Special Enemy Mechanic** - Occasionally, a Special Enemy spawns, moving faster across the screen and offering higher points.
 - **Blocks** - Four blocks are present in the Arena allowing the player to shield themselves from the monsters bullets.
 - **Asteroids** - Four asteroids traverse the screen horizontally with different speeds. They are indestructable and block the player bullets but not the monsters bullets making it harder for the player to hit the enemies.
 - **Score and Lives System** - Players earn points by destroying enemies and lose lives when hit by enemy bullets.
 - **Respawn** - Enemies always respawn when all are destroyed. The game only ends when the player loses 3 lives.


<p align="center" justify="center"> <img src="images/screenshots/monstersAndSpecialEnemy.png"/> </p> <p align="center"> <b><i>Fig 1. Monsters (X, Y and Z) and Special Enemy S</i></b> </p>

<p align="center" justify="center"> <img src="images/screenshots/pointsAndLives.png"/> </p> <p align="center"> <b><i>Fig 2. Score and Lives system</i></b> </p>

### Planned Features
- **Power-up System** - If the player destroys the Special Enemy, the ship either becomes quicker, shoot faster or gain a temporary shield.
- **Arena Selection** - Allow the player to select different arenas with varying obstacle and monster positioning.
- **Pause State** - Player can pause the game.

<p align="center" justify="center"> <img src="images/mockups/powerUp.png"/> </p> <p align="center"> <b><i>Fig 3. Power-up System</i></b> </p>


<p align="center" justify="center"> <img src="images/mockups/arenaSelection.png"/> </p> <p align="center"> <b><i>Fig 4. Arena Selection</i></b> </p>
<p align="center" justify="center"> <img src="images/mockups/pause.png"/> </p> <p align="center"> <b><i>Fig 5. Pause State</i></b> </p>


### Design

#### SEPARATING VIEW AND LOGIC FOR GAME ELEMENTS

**Problem in Context:**

Before implementing the design pattern, the rendering logic for game elements such as Monster, Ship, and Bullet was mixed with their behavior and state logic. This resulted in the following issues:
 - The Single Responsibility Principle was violated, as classes like Monster were responsible for both tracking their state (e.g., position, health) and rendering themselves on the screen.
 - If we were to change the rendering method in the future (e.g., switching from Lanterna to another library), it would require modifying the core game logic, increasing the risk of introducing bugs.
 - Testing was difficult, as visual behavior was tightly coupled to game state.
   
For example, the initial implementation of Monster included methods to both determine its position in the arena and directly display it on the screen. This made it challenging to update rendering logic without affecting gameplay logic.

**The Pattern:**

The **Model-View-Controller (MVC)** pattern was applied. This pattern was selected because it separates the concerns of state management (Model), rendering (View), and user input handling (Controller). It fit the existing design context by:
 - Keeping the model classes like Monster and Bullet focused solely on maintaining their state and behavior.
 - Delegating the rendering logic to corresponding Viewer classes such as MonsterViewer and BulletViewer.
 - Centralizing input handling and game state transitions in Controller classes.

This clear separation allowed flexibility in updating rendering logic and improved maintainability and testability.

**Implementation:**

The following UML diagram illustrates how the roles of the MVC pattern were mapped to the concrete design classes:
 - Model: Monster, Bullet, Ship, and other game elements. These classes handle game-specific logic like movement, collision detection, and state management. Example: [Monster Class](src/main/java/org/example/model/Monster.java)
 - View: MonsterViewer, BulletViewer, ArenaViewer. These classes are responsible for rendering the corresponding model elements on the screen. Example: [MonsterViewer Class](src/main/java/org/example/viewer/game/MonsterViewer.java)
 - Controller: GameController, GameOverController, MenuController, and others. These handle user input and update the model appropriately. Example: [GameController Class](src/main/java/org/example/controller/GameController.java)

The key associations between these layers:
 - The Viewer classes observe the Model classes to render the current state.
 - The Controller classes manipulate the Model classes in response to user inputs.

<p align="center" justify="center"> <img src="images/uml/MVC.png"/> </p> <p align="center"> <b><i>Fig 6. Model, Controller, and Viewer design pattern</i></b> </p>

**Consequences:**
The adoption of the MVC pattern had the following benefits:
 - Improved Separation of Concerns: Each class has a clear and singular responsibility, aligning with the Single Responsibility Principle.
 - Ease of Updates: Changing the rendering logic (e.g., adopting a new graphics library) now requires modifying only the View layer, leaving the Model and Controller untouched.
 - Testability: Unit testing of game logic became easier because the Model classes are independent of rendering and input handling.
 - Scalability: Adding new game elements, such as a SpecialEnemy, requires creating a new model and viewer class without affecting other layers.

The downside was an increase in the number of classes and a slight overhead in managing their interactions. However, this trade-off was acceptable given the substantial improvements in maintainability and flexibility.


#### SEPARATING GAME STATES FOR MENU, PLAYING, AND GAME OVER

**Problem in Context:**

Initially, the game logic for handling menu navigation, gameplay, and game-over screens was implemented in a single class. This approach led to:
 - Again, a violation of the Single Responsibility Principle, as one class handled multiple distinct states.
 - Complex and hard-to-maintain code with long if-else or switch statements to manage transitions and state-specific behavior.
 - Difficulty in extending functionality, such as adding a pause state or other game modes.

For example, the original implementation used a GameState variable with multiple conditions, which made it error-prone to add new states or modify transitions.

**The Pattern:**

The **State Design Pattern** was applied. This pattern allows an object to alter its behavior when its internal state changes. It was chosen because:
 - It encapsulates state-specific behavior into separate classes, making the code more modular.
 - Transitions between states become explicit, improving readability and maintainability.

**Implementation:**

The following UML diagram illustrates the roles and their mapping to the application classes:
 - Context: Game class, which maintains a reference to the current state.
 - State Interface: GameState, defining the common methods for all states.
 - Concrete States: MenuState, PlayingState, and GameOverState, implementing state-specific behavior.

Relevant code links:

 - [Game Class](src/main/java/org/example/Game.java)
 - [GameState Class](src/main/java/org/example/states/GameState.java)
 - [MenuState Class](src/main/java/org/example/states/MenuState.java)
 - [PlayingState Class](src/main/java/org/example/states/PlayingState.java)
 - [GameOverState Class](src/main/java/org/example/states/GameOverState.java)

<p align="center" justify="center"> <img src="images/uml/stateUML.png"/> </p> <p align="center"> <b><i>Fig 7. State Design Pattern</i></b> </p>

**Consequences:**

Benefits:
 - Explicit representation of each game state, making the code easier to understand and modify.
 - Adding new states (e.g., PauseState) becomes straightforward without affecting existing states.
 - Removes reliance on complex conditional logic.

Liabilities:
 - Introduces more classes, which increases complexity in terms of file management.
 - Requires careful handling of state transitions to avoid bugs.

#### SHARING POSITION LOGIC AMONG GAME ELEMENTS

**Problem in Context:**

Game elements such as Monster, Ship, Bullet, and Block required common functionality to manage their positions. Initially, this logic was duplicated across multiple classes, leading to:
 - Code redundancy and duplication.
 - Increased risk of inconsistencies when updating position-related logic.

**The Pattern:**

The **Template Method Design Pattern** was applied. This pattern is used to define the skeleton of an algorithm in a base class while allowing subclasses to implement specific steps. It was selected because:
 - It centralizes shared behavior in an abstract base class.
 - It allows subclasses to inherit the shared logic while customizing additional behavior.
    
**Implementation:**

The following UML diagram illustrates how the pattern roles were mapped:
 - Abstract Class: ArenaElement, defining shared methods like getPosition and setPosition.
 - Concrete Classes: Monster, Ship, Bullet, Block, and others, inheriting from ArenaElement.

Relevant code links:
 - [ArenaElement Abstract Class](src/main/java/org/example/model/ArenaElement.java)
 - [Monster Class](src/main/java/org/example/model/Monster.java)
 - [Bullet Class](src/main/java/org/example/model/Bullet.java)

<p align="center" justify="center"> <img src="images/uml/templateUML.png"/> </p> <p align="center"> <b><i>Fig 8. Template Method Design Pattern</i></b> </p>

**Consequences:**

Benefits:
 - Centralized position logic ensures consistency across all game elements.
 - Reduces code duplication, making maintenance easier.

Liabilities:
 - Tightly couples subclasses to the base class, making refactoring challenging if the shared logic needs to change significantly.

#### GROUPING AND MANAGING MONSTERS AS A SINGLE UNIT

**Problem in Context:** Managing individual monsters became unefficient when implementing operations that should affect either all monsters ( like moving a row ) or individual monsters.

The initial approach required iterating over all monsters and applying the operation manually, which led to an increased complexity in managing collective operations like group updates.

**The Pattern:**

The Composite Design Pattern was applied. This pattern treats individual objects and compositions of objects uniformly by defining a common interface for both. It was chosen because:
 - It allows treating individual monsters and groups of monsters as a single entity.
 - It simplifies group-based operations, like updating or damaging all monsters at once (although not implemented yet, it could very easily be useful in a future implementation).

**Implementation:**

he following UML diagram illustrates the design:
 - Component Interface: MonsterComponent, defining methods such as update() and hit().
 - Leaf Class: Monster, representing individual monsters.
 - Composite Class: MonsterGroup, containing a collection of Monster objects.

Relevant code links:
 - [MonsterComponent Interface](src/main/java/org/example/model/MonsterComponent.java)
 - [Monster Class](src/main/java/org/example/model/Monster.java)
 - [MonsterGroup Class](src/main/java/org/example/model/MonsterGroup.java)

<p align="center" justify="center"> <img src="images/uml/compositeUML.png"/> </p> <p align="center"> <b><i>Fig 9. Composite Design Pattern</i></b> </p>

**Consequences:**
Consequences

Benefits:
 - Enables treating individual monsters and groups of monsters uniformly.
 - Simplifies group operations, such as moving all monsters together or applying area damage.

Liabilities:
 - Introduces an additional layer of abstraction, which may slightly increase complexity.

### Known Code Smells
We used errorprone and eleminated all the known code smells

### Testing
Coverage Report

<p align="center" justify="center"> <img src="images/screenshots/testingCoverage.png"/> </p> <p align="center"> <b><i>Fig 10. Test coverage screenshot</i></b> </p>


Mutation Testing Report
[View Mutation Testing Report](pitest/index.html)
[View Mutation Testing Report](http://localhost:63342/LDTS_Project/pitest/org.example.model/index.html)

### Self-Evaluation

The project was a collaborative effort, with significant contributions from all team members.
 - Duarte Bragança: 33.3%
 - João Martins: 33.3%
 - Tomás Freire: 33.3%


