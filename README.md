Features:
  - Players can shoot, dodge, and hide behind destructible blocks while fighting waves of the monsters.
  - Monsters can shoot bullets randomly.

Current problems:
  - The Arena class currently handles a wide range of responsibilities, such as managing monsters, blocks, the ship, and bullets. This tight coupling makes the code harder to maintain or expand since changes to one component can easily ripple through the rest of the system. we plan to break it into specialized components as the game grows.

Design Patterns in use:
  - Composite Pattern for Monsters
      - The Monster class hierarchy provides a shared structure for all monsters, with the potential for unique behaviors in each subclass (for now the only thing that differs from the monsters are the display). However, if these subclasses don’t evolve to have meaningful differences, they might add unnecessary complexity. Alternatively, we could shift to a single Monster class with behavior defined dynamically.
  - Potential for Observer Pattern
      - Although not implemented yet, we’re considering an observer pattern for managing bullets. For instance, when the Ship or a Monster shoots, it could notify a centralized system to handle bullet creation, reducing dependencies between classes. Implementing this pattern would reduce Arena's responsibility and improve the decoupling of entities. However, it might add complexity in terms of managing event subscriptions and notifications.
    
