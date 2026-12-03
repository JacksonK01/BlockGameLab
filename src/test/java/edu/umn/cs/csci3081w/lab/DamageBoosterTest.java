package edu.umn.cs.csci3081w.lab;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.*;
import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.game.util.Vector2D;
import edu.umn.cs.csci3081w.lab.api.decorator.ItemDecorator;
import edu.umn.cs.csci3081w.setup.GamePanel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DamageBoosterTest {
    private static final Vector2D ORIGIN = new Vector2D(0, 0);

    private PlayerEntity player;
    private World world;
    private int damage;

    @BeforeEach
    public void setup() {
        GamePanel gamePanel = new GamePanel();
        gamePanel.setSize(100, 100);
        this.world = new World(gamePanel);
        this.player = (PlayerEntity) world.spawnEntity("player", ORIGIN);
        Item sword = world.spawnItem("sword", ORIGIN).getItem();
        Assertions.assertNotNull(sword);
        this.damage = sword.getDamage();
        world.tick(1);
    }

    @Test
    public void testIncrease() {
        world.spawnEntity("damageBooster", ORIGIN);
        world.tick(1);

        Item hand = player.itemBeingHeld();
        Assertions.assertNotNull(hand);
        assertEquals(damage + 1, hand.getDamage());

        world.spawnEntity("damageBooster", ORIGIN);
        world.tick(1);

        hand = player.itemBeingHeld();
        Assertions.assertNotNull(hand);
        assertEquals(damage + 2, hand.getDamage());
    }

    @Test
    public void testIncreaseDecrease() {
        world.spawnEntity("damageBooster", ORIGIN);
        world.tick(1);

        Item hand = player.itemBeingHeld();
        Assertions.assertNotNull(hand);
        assertEquals(damage + 1, hand.getDamage());

        world.spawnEntity("damageBooster", ORIGIN);
        world.tick(1);

        hand = player.itemBeingHeld();
        Assertions.assertNotNull(hand);

        assertEquals(damage + 2, hand.getDamage());

        Entity e = world.spawnEntity("zombie", ORIGIN);
        world.tick(1);

        hand = player.itemBeingHeld();
        Assertions.assertNotNull(hand);
        assertEquals(damage + 1, hand.getDamage());

        while(player.getCooldown() > 0) {
            world.tick(1);
        }

        e.setPos(ORIGIN);
        player.setPos(ORIGIN);
        world.tick(1);

        hand = player.itemBeingHeld();
        Assertions.assertNotNull(hand);
        assertEquals(damage, hand.getDamage());

        while(player.getCooldown() > 0) {
            world.tick(1);
        }

        e.setPos(ORIGIN);
        player.setPos(ORIGIN);
        world.tick(1);

        assertEquals(damage, hand.getDamage());
    }

    @Test
    public void testInteraction() {
        world.spawnEntity("damageBooster", ORIGIN);
        world.tick(1);
        world.spawnEntity("damageBooster", ORIGIN);
        world.tick(1);

        Item hand = player.itemBeingHeld();
        Assertions.assertNotNull(hand);
        assertInstanceOf(ItemDecorator.class, hand);
        int expectedDamage = damage + 2;
        assertEquals(expectedDamage, hand.getDamage());

        LivingEntity livingEntity = (LivingEntity) world.spawnEntity("zombie", player.getPos().add(new Vector2D(player.getBoundingBox().getWidth(), 0)));
        assertEquals(LivingEntity.MAX_HEALTH, livingEntity.getHealth());

        world.tick(1);
        assertEquals(LivingEntity.MAX_HEALTH - expectedDamage, livingEntity.getHealth());
    }
}
