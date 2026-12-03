package edu.umn.cs.csci3081w.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.*;
import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.game.util.Vector2D;
import edu.umn.cs.csci3081w.setup.GamePanel;
import org.junit.jupiter.api.Test;

public class CollisionEngineTest {
    @Test 
    public void playerAndZombieCollisionTest() {
        GamePanel gamePanel = new GamePanel();
        World world = new World(gamePanel);
        CollisionEngine c = new CollisionEngine(world);
        Vector2D vec = new Vector2D(0, 0);
        PlayerEntity player = (PlayerEntity) world.spawnEntity("player", vec);
        ZombieEntity zombie = (ZombieEntity) world.spawnEntity("zombie", vec);
        Vector2D playerPos1 = player.getPos();
        Vector2D zombiePos1 = zombie.getPos();
        int health = player.getHealth();
        int cooldown = player.getCooldown();
        c.tick(2);
        assertEquals(health - 1, player.getHealth());
        assertNotEquals(cooldown, player.getCooldown());
        Vector2D playerPos2 = player.getPos();
        Vector2D zombiePos2 = zombie.getPos();
        assertNotEquals(playerPos2, zombiePos2);
        assertNotEquals(playerPos1.getX(), playerPos2.getX());
        assertNotEquals(playerPos1.getY(), playerPos2.getY());
        assertNotEquals(zombiePos1.getX(), zombiePos2.getX());
        assertNotEquals(zombiePos1.getY(), zombiePos2.getY());
    }

    @Test 
    public void noCollisionTest() {
        GamePanel gamePanel = new GamePanel();
        World world = new World(gamePanel);
        CollisionEngine c = new CollisionEngine(world);
        Vector2D vec1 = new Vector2D(0, 0);
        Vector2D vec2 = new Vector2D(100, 100);
        PlayerEntity player = (PlayerEntity) world.spawnEntity("player", vec1);
        ZombieEntity zombie = (ZombieEntity) world.spawnEntity("zombie", vec2);
        Vector2D playerPos1 = player.getPos();
        Vector2D zombiePos1 = zombie.getPos();
        int health = player.getHealth();
        int cooldown = player.getCooldown();
        c.tick(2);
        assertEquals(health, player.getHealth());
        assertEquals(cooldown, player.getCooldown());
        Vector2D playerPos2 = player.getPos();
        Vector2D zombiePos2 = zombie.getPos();
        assertNotEquals(playerPos2, zombiePos2);
        assertEquals(playerPos1.getX(), playerPos2.getX());
        assertEquals(playerPos1.getY(), playerPos2.getY());
        assertEquals(zombiePos1.getX(), zombiePos2.getX());
        assertEquals(zombiePos1.getY(), zombiePos2.getY());
    } 

    @Test 
    public void outOfBoundsTest() {
        GamePanel gamePanel = new GamePanel();
        gamePanel.setSize(1000, 800);
        World world = new World(gamePanel);
        CollisionEngine c = new CollisionEngine(world);
        Vector2D vec = new Vector2D(-2000, -2000);
        PlayerEntity player = (PlayerEntity) world.spawnEntity("player", vec);
        c.checkOutOfBounds(player);
        assertEquals(0, player.getPos().getX());
        assertEquals(0, player.getPos().getY());
    }

    @Test 
    public void pickingUpItemTest() {
        GamePanel gamePanel = new GamePanel();
        World world = new World(gamePanel);
        CollisionEngine c = new CollisionEngine(world);
        Vector2D vec = new Vector2D(0, 0);
        PlayerEntity player = (PlayerEntity) world.spawnEntity("player", vec);
        Item i = world.spawnItem("sword", vec).getItem();
        c.tick(2);
        assertSame(i, player.itemBeingHeld());
    }
}
