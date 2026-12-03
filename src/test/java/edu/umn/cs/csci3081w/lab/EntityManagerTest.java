package edu.umn.cs.csci3081w.lab;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.*;
import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.game.util.Vector2D;
import edu.umn.cs.csci3081w.setup.GamePanel;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class EntityManagerTest {
    public EntityManager newEntityManager() {
        GamePanel gamePanel = new GamePanel();
        World world = new World(gamePanel);
        EntityManager em = new EntityManager(world);
        return em;
    }

    public ItemEntity newItem() {
        GamePanel gamePanel = new GamePanel();
        World world = new World(gamePanel);
        ItemEntity i = new ItemEntity(world);
        return i;
    }

    @Test
    public void testLivingEntities() {
        int offset = 20;
        EntityManager em = newEntityManager();
        Vector2D vec = new Vector2D(offset, offset);

        // spawnEntity
        Entity e = em.spawnEntity("zombie", vec);
        assertNotNull(e);
        List<LivingEntity> livingEntities = em.getLivingEntities();
        List<Entity> entities = em.getEntities();
        int numLivingEntities = livingEntities.size();
        assertEquals(1, numLivingEntities);
        assertSame(e, livingEntities.get(0));
        int numEntities = entities.size();
        assertEquals(0, numEntities);

        List<Entity> allEntities = em.getAllEntities();
        assertEquals(1, allEntities.size());

        // despawnEntity
        em.despawnEntity(e);
        int numLivingEntities2 = em.getLivingEntities().size();
        assertEquals(0, numLivingEntities2);

        List<Entity> allEntities2 = em.getAllEntities();
        assertEquals(0, allEntities2.size());
    }

    @Test
    public void testOtherEntities() {
        double pX = (double) 100;
        double pY = (double) 100;
        Vector2D vec = new Vector2D(pX + 100, pY + 100);
        EntityManager em = newEntityManager();
        Item i = em.spawnItem("sword", vec).getItem();
        assertNotNull(i);
        List<Entity> entities = em.getEntities();
        int numEntities = entities.size();
        assertEquals(1, numEntities);
        List<Entity> allEntities = em.getAllEntities();
        assertEquals(1, allEntities.size());
    }

    @Test
    public void testFactory() {
        EntityManager em = newEntityManager();

        Random random = new Random();
        int MAX = random.nextInt(10, 30);
        Vector2D origin = new Vector2D(0, 0);
        for(int i = 0; i < MAX; i++) {
            Entity zombie = em.spawnEntity("zombie", origin);
            assertInstanceOf(ZombieEntity.class, zombie);
        }

        MAX = random.nextInt(10, 30);
        for(int i = 0; i < MAX; i++) {
            Entity player = em.spawnEntity("player", origin);
            assertInstanceOf(PlayerEntity.class, player);
        }

        MAX = random.nextInt(10, 30);
        for(int i = 0; i < MAX; i++) {
            Entity booster = em.spawnEntity("damageBooster", origin);
            assertInstanceOf(DamageBoosterEntity.class, booster);
        }
    }
}
