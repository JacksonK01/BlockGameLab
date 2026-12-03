package edu.umn.cs.csci3081w.game;

import edu.umn.cs.csci3081w.game.entity.LivingEntity;
import edu.umn.cs.csci3081w.lab.CollisionEngine;
import edu.umn.cs.csci3081w.game.entity.Entity;
import edu.umn.cs.csci3081w.lab.EntityManager;
import edu.umn.cs.csci3081w.game.entity.ItemEntity;
import edu.umn.cs.csci3081w.game.entity.PlayerEntity;
import edu.umn.cs.csci3081w.game.input.KeyHandler;
import edu.umn.cs.csci3081w.game.interfaces.*;
import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.lab.DamageBoosterSystem;
import edu.umn.cs.csci3081w.game.util.Vector2D;
import edu.umn.cs.csci3081w.game.ui.UIManager;
import edu.umn.cs.csci3081w.lab.WaveCoordinator;
import edu.umn.cs.csci3081w.setup.GamePanel;

import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class World implements Tickable, Renderable, Spawner {
    public static int TILE_SIZE = 64;

    private static final Color PRIMARY_GREEN = new Color(79, 121, 66);
    private static final Color SECONDARY_GREEN = new Color(53, 94, 59);

    private final GamePanel gamePanel;
    private final KeyHandler keyHandler = new KeyHandler();
    private final UIManager uiManager;
    private final CollisionEngine collisionEngine;
    private final WaveCoordinator waveCoordinator;
    private final DamageBoosterSystem damageBoosterSystem;
    private final EntityManager entityManager;

    public World(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
        this.collisionEngine = new CollisionEngine(this);
        this.waveCoordinator = new WaveCoordinator(this);
        this.damageBoosterSystem = new DamageBoosterSystem(this, waveCoordinator.getStartOfWaveSubject(), collisionEngine.getCollisionSubject());
        // TODO Task 4, change constructor of UIManager here
        this.uiManager = new UIManager(this, waveCoordinator.getStartOfWaveSubject(), damageBoosterSystem.getSubject());
        this.entityManager = new EntityManager(this);
    }

    //Runs right before the game loop starts
    public void onRun() {
        gamePanel.addKeyListener(keyHandler);

        double pX = (double) (gamePanel.getWidth() / 2) - ((double) TILE_SIZE / 2);
        double pY = (double) (gamePanel.getHeight() / 2) - ((double) TILE_SIZE / 2);
        spawnEntity("player", new Vector2D(pX, pY));
        spawnItem("sword", new Vector2D(pX + 100, pY + 100));
    }

    public void searchAreaEntities(Rectangle areaToSearch, Consumer<Entity> actionOnEntity) {
        for (Entity e : getEntities()) {
            if (e.getBoundingBox().intersects(areaToSearch)) {
                actionOnEntity.accept(e);
            }
        }
    }

    @Override
    public Entity spawnEntity(String type, Vector2D pos) {
        return entityManager.spawnEntity(type, pos);
    }

    @Override
    public ItemEntity spawnItem(String item, Vector2D pos) {
        return entityManager.spawnItem(item, pos);
    }

    public ItemEntity setItem(Item item, Vector2D pos) {
        ItemEntity itemEntity = entityManager.addItem(item);
        itemEntity.setPos(pos);
        return itemEntity;
    }

    public KeyHandler getKeyHandler() {
        return this.keyHandler;
    }

    // This returns a new instance of a list with the same entities.
    // Only entities can be modified, but the list itself cannot.
    public List<Entity> getEntities() {
        return this.entityManager.getAllEntities();
    }

    public EntityManager getEntityManager() {
        return this.entityManager;
    }

    public Rectangle getWorldSize() {
        return new Rectangle(0, 0, gamePanel.getWidth(), gamePanel.getHeight());
    }

    public boolean isGameOver() {
        for(Entity e : getEntities()) {
            if(e instanceof PlayerEntity) {
                return false;
            }
        }
        return true;
    }

    public boolean areHostileEntitiesGone() {
        for(LivingEntity livingEntity : entityManager.getLivingEntities()) {
            if(livingEntity.isHostile()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void tick(float dt) {
        waveCoordinator.tick(dt);
        collisionEngine.tick(dt);

        List<Entity> entities = getEntities();
        for (Entity entity : entities) {
            entity.tick(dt);
            collisionEngine.checkOutOfBounds(entity);
        }
    }

    @Override
    public void render(Graphics2D g2) {
        drawBackground(g2);
        entityManager.render(g2);
        uiManager.render(g2);
    }

    private void drawBackground(Graphics2D g2) {
        int rows = (gamePanel.getWidth() / TILE_SIZE) + 1;
        int cols = (gamePanel.getHeight() / TILE_SIZE) + 1;
        for(int i = 0; i < rows; i++) {
            int x = i * TILE_SIZE;
            for(int j = 0; j < cols; j++) {
                Color toUse;
                if(i % 2 == 0) {
                    toUse = PRIMARY_GREEN;
                } else {
                    toUse = SECONDARY_GREEN;
                }
                int y = j * TILE_SIZE;
                g2.setColor(toUse);
                g2.fillRect(x, y, TILE_SIZE, TILE_SIZE);
            }
        }
    }
}
