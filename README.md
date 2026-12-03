# Block Game Lab

**Lab resources:**

[Lecture 13 \- Design Patterns 1](https://docs.google.com/presentation/d/127m5B9_rdCX43p7WVtB4cwxRhh0LzPcCKRxPX2zW5Bk/edit?slide=id.p#slide=id.p)

[Lecture 14 \- Design Patterns 2](https://docs.google.com/presentation/d/1-ta8jFga1b2Cc1PDJ_CJKHCh5G0nHsx8msKn3tccoeg/edit?slide=id.p#slide=id.p)

**Controls for lab:** WASD for movement. Space bar for interacting with your currently held item.

To run the project, type `./gradlew run` into the terminal. To only run tests, run `./gradlew test`

Lab Requires Java 21. 

## Preface
For this lab, you will be interacting with the Block Game codebase. This codebase is designed to emulate a game engine for running a realtime game. To understand some of the code written here, we have to cover a few topics when it comes to game development.  
**Ticking** \- For game development, a tick is a step within the game, similar to the VTS simulator’s update() method. Each tick is where game logic is computed. For this game, we target 60 ticks per second aka 60 FPS. Inside of the codebase, you’ll commonly see classes have the method tick(float delta), this is where the tick occurs. The delta parameter is the time between two tick intervals in seconds.   
**Vectors** \- This class is located in the util/Vector2D class. This vector class is meant to model mathematical vectors in two dimensional spaces. For this lab, you should understand that a vector contains only an x and y element, and the methods in the class are for common operations on vectors, like finding dot product, or normalizing. It is also good to know that this class is immutable so any operations on a vector creates a copy.  
**Entity** \- An entity is something that exists within the world of the game. An example of this is the PlayerEntity, which is where you will interact with the world. This PlayerEntity is spawned into the world and interacts with other entities like the ZombieEntity. The PlayerEntity is also capable of picking up ItemEntity, which is a unique type of Entity. PlayerEntity and ZombieEntity are both instances of LivingEntity while an ItemEntity is just an Entity. To learn more about these concepts, please navigate to `src/main/java/edu/umn/cs/csci3081w/game/entity`.

**Rules of The Game** \- The game itself is fairly simple, the blue square is the player entity, green squares are zombie entities. At the start of the game a sword will spawn in, you have to walk into it for the player to pick it up. Waves of zombies will spawn and once you clear a wave, a new wave of zombies spawn. You can track your current wave with the wave counter UI in the top left corner. At the start of each wave, a damage booster entity will spawn only if there is no damage booster left in the world, and the player has collected fewer than 5\. Damage booster entities are represented by a sprite with a sword and arrow pointed upward. The player must be holding an item to collect a damage booster. Having the player walk into this entity will make the currently held item increase in damage by 1\. A player will lose a level of damage boost by being hit by a zombie. The total amount of damage boosters collected is reflected by the top left corner in the UI. Please watch this short video that demonstrates the game’s basic functionality. It is integral that you watch this video before doing task 2 and 3\.   
[Watch this Video Demo](https://drive.google.com/file/d/1oc3Lt_he6MNGgkkic1W0Z9E96qKb62sK/view?usp=drive_link)

**Most work done in this lab will be in the following folder:** `src/main/java/edu/umn/cs/csci3081w/lab`

## Part 1: Bug Fixes/Refactor
### Task 1: UML 
Create a new branch for task 1\. Navigate to `src/main/java/edu/umn/cs/csci3081w/lab/solution`. Here you will find a drawio file. Your job is to open it and finish the relationships for only the classes listed. You do not need to diagram the entire codebase, just only diagram the relationships for the classes in the starter file. Please open the codebase and study the relationship these classes have with each other before starting. Once done, make sure your modified changes to the file are noticed by git and merge and push.

Here is what your starter UML should look like:  
![Starter UML Image](./readme-resources/images/image1.png)

### Before Continuing Part 1:
I must reiterate, it is pivotal for task 2 and 3 that you've watched the demo video. Please go back to the Preface section and watch the video in the **Rules of The Game** paragraph if you haven't already. 

### Task 2: Bug Fix 1
Before doing this task, attempt to build and run the software. You should notice the Block Game contains a bug\! This bug is causing random entities to spawn. Lets find this bug, navigate to src/main/java/edu/umn/cs/csci3081w/lab/EntityManager.java. The bug is currently located inside of the EntityManager class. The bug has to do with how entities are spawning, let's go see how entities spawn. EntityManager is using a creational pattern known as a factory to create instances of entities. The bug seems to be that the game is using a random factory?\! Your job as a developer here is to first report the bug in GitHub by creating an Issue and link a branch to it. Report these findings in your GitHub Issue. Create a new factory using the interface in lab/api/factory/EntityFactory.java.    
Your new factory should be able to map the following inputs to outputs:

| String | Entity |
| :---- | :---- |
| “player” | PlayerEntity() |
| “zombie” | ZombieEntity() |
| “damageBooster” | DamageBoosterEntity() |

If you are confused, check how the random factory works, or check how the item factory works. Both of which are contained in `src/main/java/edu/umn/cs/csci3081w/game/pattern/factory`.  
To complete this task:

* Create a GitHub Issue
    * You should add a title, a summary of the bug, your version of the BlockGame software (1.0), your operating system, steps to reproduce the bug, the expected behavior, and the observed behavior.
    * Label the issue as a bug and assign the issue to yourself on GitHub.
* Create a new branch
* Create a new factory class that implements the provided interface. Your new factory class should be in the `src/main/java/edu/umn/cs/csci3081w/lab/solution` folder.
* Modify EntityManager’s constructor to use your new factory instead of the random factory (Hint: this is a one line change).
* If done correctly, the game should be able to start and have consistent entity spawning.
* Commit and push your changes with `git push -u origin HEAD`
* Create a pull request with the branch.
* Connect the pull request to the GitHub Issue and then merge into main.

Once these tasks are completed, the bug should be removed and entity spawning should look like the demo video.

### Task 3: Bug Fix 2
We have noticed another bug\! When the player collides with the damage booster entity, the player’s sword disappears\!. What should happen is that the player’s item has a damage increase of 1 and the player still holds onto their sword. It seems like the functionality is missing (You can notice this visually via the red particle that spawns on an entity when they take damage). The sword item the player is holding should do \+1 damage for each damage booster collected, but currently there is no increase. Lets create a GitHub Issue to report this. You can fix this very easily by consulting the structural design pattern known as a decorator.   
To complete this task:

* Create a GitHub Issue
    * You should add a title, a summary of the bug, your version of the BlockGame software (1.0), your operating system, steps to reproduce the bug, the expected behavior, and the observed behavior.
    * Label the issue as a bug and assign the issue to yourself on GitHub.
* Create a new branch
* Navigate to `src/main/java/edu/umn/cs/csci3081w/lab/api/decorator/ItemDecorator.java` and study its content.
* In the src/main/java/edu/umn/cs/csci3081w/lab/solution folder, create a new concrete decorator for damage boosting that extends ItemDecorator.
* Override all necessary methods and forward them to the item attribute.
* Within your concrete decorator, you should modify getDamage() to add one damage per decorator level (Consult the slides for better understanding if needed).
* Navigate to `src/main/java/edu/umn/cs/csci3081w/lab/DamageBoosterSystem.java`
* Find the onEntityCollideBooster method and study how this works
* Replace the comment with your change(s) to incorporate your concrete decorator. (Hint: The item holder needs a new item here)
* Commit and push your changes with `git push -u origin HEAD`
* Create a pull request with the branch.
* Connect the pull request to the GitHub Issue and then merge into main.

Once completed, you should now run the game and be able to boost the damage output of your sword. Take note of the red damage particles on an entity that display your damage output. This should be correlated to the amount of damage boosters collected. Do note that when you press space while holding a sword, you can do a strike, in which if you hit any entity within the range of the strike, it does \+1 damage. This is unrelated to the task at hand, but it may cause confusion.

### Task 4: Refactor
As a software engineer, we’ve noticed an opportunity for a refactor. Navigate to DamageBoosterSystem.java, and then on a separate tab, navigate to `src/main/java/edu/umn/cs/csci3081w/game/ui/UIManager.java`. Take notice of the coupling inside of UIManager. Specifically look in the render() method. UIManager is polling DamageBoosterSystem for the amount of boosters collected every time render() is called. Conceptually this does not make sense, the UIManager should not be aware of the DamageBoosterSystem class. UIManager’s only responsibility is drawing and managing the UI for the World, but now it’s scope is increasing by having a reference to DamageBoosterSystem. We should use a behavioral design pattern here instead. Let's create an observer pattern.   
To complete this task:

* Create a new branch
* Navigate to `src/main/java/edu/umn/cs/csci3081w/lab/api/observer`. There are two interfaces here, study these interfaces.
* Inside of the `src/main/java/edu/umn/cs/csci3081w/lab/solution` folder, create a new concrete subject with its state being the collected amount of damage boosters (The attribute in DamageBoosterSystem.java).
* Your concrete subject should implement the interface as Subject\<Integer\>.
* Your concrete subject needs a method to set it’s state.
* Perform the following on DamageBoosterSystem.java:
    * Add an attribute to DamageBoosterSystem for your new concrete subject class.
    * In the constructor, set this attribute equal to your new concrete subject.
    * Remove the getAmountOfBoostersCollected() method.
    * Add a getter method with a return type of Subject\<Integer\> which returns the new attribute for your concrete subject.
    * Modify onEntityCollideBooster() method to set the subject’s state **after** the amount of boosters is incremented. Then call notifyObservers() on your subject.
    * Modify onPlayerCollideZombie() method to set the subject’s state **after** the amount of boosters is decreased. Then call notifyObservers() on your subject.
* Perform the following on UIManager.java
    * Remove the DamageBoosterSystem system attribute.
    * Remove DamageBoosterSystem system from the constructor
    * Add a new parameter to the constructor for Subject\<Integer\> (Your new concrete subject will be passed into here.
    * Within the constructor, attach a new observer to the subject where you set the attribute boostCollected. (NOTE: This should look extremely similar to what's happening to waveSubject in this constructor)
    * In render(), remove the line that sets boostCollected. (You can remove the comment above it as well)
* Navigate to `src/main/java/edu/umn/cs/csci3081w/game/World.java`’s constructor.
* Fix UIManager’s call to the constructor by calling the new getter method in DamageBoosterSystem to pass in the new subject.
* Build and run the software and ensure that the UI correctly displays the correct amount of damage boosters collected.
* Push all changes `git push -u origin HEAD`.
* Create a pull request with the branch.
* Merge the PR into main.

Take note of this solution, and how the observer solved the polling and coupling problem. Now UIManager has no idea about DamageBoosterSystem. UIManager now doesn’t constantly poll DamageBoosterSystem for amountOfBoostersCollected. This design is more scalable for maintainability in a large system.

Before starting part 2, ensure all tests pass (`./gradlew test`).
## Part 2: Addition/Contributions
### Task 5: New Entity  
Do note that this is the hardest task of part 2,
do not feel discouraged and please reach out if anything is confusing or difficult to understand.
Since we are getting more familiar with this codebase, this task involves creating a new LivingEntity type. This task will take some research and development, and may be more involved than the last few tasks. **It is recommended that you read through the entire task before starting.** Before starting, you should navigate to `src/main/java/edu/umn/cs/csci3081w/lab/CollisionEngine`’s constructor. Here is a brief explanation of how CollisionEngine’s observer pattern works.  
Here is an example:

```java
    this.entityCollisionSubject.attach(PlayerEntity.class, ZombieEntity.class, (player, zombie) -> {
        player.damage(1, zombie); 
    });
```

Lets walk through each parameter of this attach() method.

| Parameter                                      | Explanation                                                         |
|------------------------------------------------|---------------------------------------------------------------------|
| `PlayerEntity.class`                            | The first type the observer will look for                           |
| `ZombieEntity.class`                             | The type the observer will look for overlapping with the first type |
| `(player, zombie) -> {player.damage(1, zombie);}` |The action when these two entity types collide. We are utilizing a lambda function here.

The observer you're attaching to activates when the first two entity types collide and runs the action provided on both of them. 

To complete this task:

* Create a new branch
* Study `src/main/java/edu/umn/cs/csci3081w/game/entity/LivingEntity.java` (It may also be helpful to study the parent class Entity.java as well).
* Study PlayerEntity or ZombieEntity to see concrete examples.
* Place the new entity in the `src/main/java/edu/umn/cs/csci3081w/lab/solution` directory.
* Have it Inherit LivingEntity.java **(NOT Entity.java)**
* Needs to have a new color (Cannot be Green or Blue)
* Add your new entity to the factory created from task 2.
* Must have unique functionality involved with its AI. This is best achievable by overriding the tick() method. See ZombieEntity for an AI example.
* Navigate to CollisionEngine
    * Inside the CollisionEngine constructor, add a new observer for a unique functionality when colliding with the following entities:
        * PlayerEntity
        * ZombieEntity
* Push all changes `git push -u origin HEAD`.
* Create a PR in GitHub and merge into the main branch.

Your new attached observers in CollisionEngine should look something like this:
```java
    this.entityCollisionSubject.attach(YourNewEntity.class, PlayerEntity.class, (entity, player) -> {
        //Some functionality
    });
```
Ensure you have one for the zombie entity as well.

**For Testing**: it would be good for you to add your new entity to the factory pretty soon after creating it. Then to actually get your entity to spawn in the world, navigate to `src/main/java/edu/umn/cs/csci3081w/game/World.java`’s onRun() method, and calling spawnEntity() with your new entity. Do note, that you will have to remove any testing code that’s left here, otherwise it will be penalized.

### Task 6: New Strategy Pattern
Before doing this task, make sure to remove any testing code from the previous task. With a new entity created, you’ll want to see it actually spawn in as a part of the waves. For this task, navigate `src/main/java/edu/umn/cs/csci3081w/lab/api/strategy` and study its content. Then create a new class implementing WaveSpawnerStrategy.java in the src/main/java/edu/umn/cs/csci3081w/lab/solution folder. For inspiration, navigate to `src/main/java/edu/umn/cs/csci3081w/game/wave` to find ZombieWaveStrategy. Your new WaveSpawnerStrategy is up to you for implementation, just make sure you have it spawn in your new entity type.   
To complete the task:

* Create new branch
* Locate Strategy Interface at `src/main/java/edu/umn/cs/csci3081w/lab/api/strategy`.
* Study src/main/java/edu/umn/cs/csci3081w/game/wave/ZombieWaveStrategy.java.
* Create a new concrete strategy class inside of the lab/solution folder.
* Have the new concrete strategy class at minimum spawn in your new entity.
* Push all changes `git push -u origin HEAD`.
* Create a PR in GitHub and merge into the main branch.

The next task will involve actually using this strategy.

### Task 7: Application of New Strategy Pattern
Once you’ve created a new Wave Strategy, open the WaveCoordinator class at `src/main/java/edu/umn/cs/csci3081w/lab/WaveCoordinator` and design an algorithm for the WaveCoordinator to pick between the ZombieWaveStrategy and your new Strategy. The algorithm is up to you, it could be completely random or dependant on which wave level the player is on.  
To complete the task:

* Create new branch
* Navigate to `src/main/java/edu/umn/cs/csci3081w/lab/WaveCoordinator`
* Modify tick() to somehow choose between your new concrete strategy and ZombieWaveStrategy.
* WaveCoordinator must still use both strategies in some way. You are not allowed to just remove ZombieWaveStrategy and replace it with yours in the constructor of WaveCoordinator.
* Push all changes `git push -u origin HEAD`.
* Create a PR in GitHub and merge into the main branch.

### Task 8: Code Review
For the final task, find as many partners in the class as you want and review how they implemented their new entity, strategy, and item (If they chose to do that). Compare and contrast how you did it, by specifically reviewing the GitHub Pull Requests. Find 3 things that you find cool/interesting about their codebase and implementation, then list them in the gradescope.

### Task 9: Extra Credit
For extra credit, you need to create a new item. This item must spawn in the world by some controllable means, preferably the item spawns in for the strategy added from task 6\. This item must add 1 new piece of functionality to it. It could be any functionality. It must be attached to the game in some meaningful way. Meaning it can’t be an item that spins in a circle and flies away after 3 seconds. Ensure this item is integrated in a quality manner, as this addition will be graded on polish, any bugs or unintended functionality will take points away here.   
Then add this item to the ItemFactory in `src/main/java/edu/umn/cs/csci3081w/game/pattern/factory/item/BasicItemFactory.java`. Put this new item in the `src/main/java/edu/umn/cs/csci3081w/lab/solution` folder.

### Final:
For turning this lab in, list the following in gradescope:

* All tests pass (`./gradlew test`)
* Your new Entity (What it is and what they do)
* Your new Strategy
* How you updated WaveCoordinator
* Findings from Task 8
* Your new Item (If you chose to do this task)