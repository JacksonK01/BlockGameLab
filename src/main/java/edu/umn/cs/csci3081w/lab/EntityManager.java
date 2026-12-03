package edu.umn.cs.csci3081w.lab;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.Entity;
import edu.umn.cs.csci3081w.game.entity.ItemEntity;
import edu.umn.cs.csci3081w.game.entity.LivingEntity;
import edu.umn.cs.csci3081w.game.interfaces.Renderable;
import edu.umn.cs.csci3081w.game.interfaces.Spawner;
import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.game.pattern.factory.entity.RandomEntityFactory;
import edu.umn.cs.csci3081w.lab.api.factory.EntityFactory;
import edu.umn.cs.csci3081w.game.pattern.factory.item.BasicItemFactory;
import edu.umn.cs.csci3081w.game.pattern.factory.item.ItemFactory;
import edu.umn.cs.csci3081w.game.util.Vector2D;
import edu.umn.cs.csci3081w.lab.solution.BasicEntityFactory;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class EntityManager implements Spawner, Renderable {
    private final List<Entity> entities;
    private final List<LivingEntity> livingEntities;
    private final EntityFactory entityFactory;
    private final ItemFactory itemFactory;
    private final World world;

    // TODO for Task 2, what should be changed in the constructor?
    public EntityManager(World world) {
        this.entities = new ArrayList<>();
        this.livingEntities = new ArrayList<>();
        this.entityFactory = new BasicEntityFactory();
        this.itemFactory = new BasicItemFactory();
        this.world = world;
    }

    public void despawnEntity(Entity entity) {
        if(entity instanceof LivingEntity) {
            livingEntities.remove(entity);
            return;
        }

        entities.remove(entity);
    }

    public ItemEntity addItem(Item item) {
        return createItemEntity(item);
    }

    // Creates a shallow copy
    public List<Entity> getAllEntities() {
        List<Entity> all = new ArrayList<>();
        all.addAll(entities);
        all.addAll(livingEntities);
        return List.copyOf(all);
    }

    @Override
    public void render(Graphics2D g2) {
        for (Entity entity : entities) {
            entity.render(g2);
        }

        for(LivingEntity livingEntity : livingEntities) {
            livingEntity.render(g2);
        }
    }

    @Override
    public Entity spawnEntity(String type, Vector2D pos) {
        Entity newEntity = entityFactory.create(type, world);
        newEntity.setPos(pos);
        if (newEntity instanceof LivingEntity livingEntity) {
            livingEntities.add(livingEntity);
        } else {
            entities.add(newEntity);
        }
        return newEntity;
    }

    @Override
    public ItemEntity spawnItem(String type, Vector2D pos) {
        Item newItem = itemFactory.create(type);
        ItemEntity itemEntity = createItemEntity(newItem);
        itemEntity.setPos(pos);
        return itemEntity;
    }

    // Creates a shallow copy
    public List<LivingEntity> getLivingEntities() {
        return List.copyOf(livingEntities);
    }

    // Creates a shallow copy
    public List<Entity> getEntities() {
        return List.copyOf(entities);
    }

    private ItemEntity createItemEntity(Item item) {
        ItemEntity itemEntity = new ItemEntity(world);
        itemEntity.setItem(item);
        entities.add(itemEntity);
        return itemEntity;
    }
}
