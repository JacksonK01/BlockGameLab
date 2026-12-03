package edu.umn.cs.csci3081w.lab;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.*;
import edu.umn.cs.csci3081w.game.interfaces.ItemHolder;
import edu.umn.cs.csci3081w.game.interfaces.Tickable;
import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.game.pattern.observer.implementation.collision.CollisionEntitySubject;
import edu.umn.cs.csci3081w.game.pattern.observer.interfaces.EntitySubject;
import edu.umn.cs.csci3081w.game.util.Vector2D;

import java.awt.*;
import java.util.List;

public class CollisionEngine implements Tickable {
    private static final Vector2D DEFAULT_VEC = new Vector2D(0.25, 0.25);

    private final World world;
    private final EntitySubject entityCollisionSubject;

    public CollisionEngine(World world) {
        this.world = world;
        this.entityCollisionSubject = new CollisionEntitySubject();

        this.entityCollisionSubject.attach(Entity.class, Entity.class, (e1, e2) -> {
            if(!e1.doesCollide() || !e2.doesCollide()) {
                return;
            }

            Vector2D distance = e1.getPos().subtract(e2.getPos());
            if(distance.getX() == 0 && distance.getY() == 0) {
                distance = DEFAULT_VEC;
            }
            distance = distance.unitNormal2D().multiply(2.5);

            e1.setPos(e1.getPos().add(distance));
            e2.setPos(e2.getPos().add(distance.flip()));
        });

        this.entityCollisionSubject.attach(PlayerEntity.class, ZombieEntity.class, (player, zombie) -> {
            player.damage(1, zombie);
        });

        this.entityCollisionSubject.attach(LivingEntity.class, ItemEntity.class, (livingEntity, itemEntity) -> {
            if(!(livingEntity instanceof ItemHolder holder)) {
                return;
            }

            Item item = itemEntity.getItem();
            if(item == null) {
                return;
            }

            holder.placeItemInHand(item);
            item.onItemPickup(livingEntity);
            world.getEntityManager().despawnEntity(itemEntity);
        });
    }

    @Override
    public void tick(float dt) {
        List<Entity> entities = world.getEntities();
        for(int i = 0; i < entities.size(); i++) {
            for(int j = i + 1; j < entities.size(); j++) {
                Entity a = entities.get(i);
                Entity b = entities.get(j);
                if(a.getBoundingBox().intersects(b.getBoundingBox())) {
                    entityCollisionSubject.setEntities(a, b);
                    entityCollisionSubject.notifyObservers();
                }
            }
        }
    }

    public void checkOutOfBounds(Entity entity) {
        Rectangle worldSize = world.getWorldSize();
        Rectangle hitbox = entity.getBoundingBox();
        if(entity.getPos().getX() < 0) {
            entity.setPos(new Vector2D(0, entity.getPos().getY()));
        }
        double width = worldSize.getWidth() - hitbox.getWidth();
        if(entity.getPos().getX() > width) {
            entity.setPos(new Vector2D(width, entity.getPos().getY()));
        }
        if(entity.getPos().getY() < 0) {
            entity.setPos(new Vector2D(entity.getPos().getX(), 0));
        }
        double height = worldSize.getHeight() - hitbox.getHeight();
        if(entity.getPos().getY() > height) {
            entity.setPos(new Vector2D(entity.getPos().getX(), height));
        }
    }

    public EntitySubject getCollisionSubject() {
        return this.entityCollisionSubject;
    }
}
