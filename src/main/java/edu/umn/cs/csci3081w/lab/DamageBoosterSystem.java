package edu.umn.cs.csci3081w.lab;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.*;
import edu.umn.cs.csci3081w.game.interfaces.ItemHolder;
import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.lab.api.decorator.ItemDecorator;
import edu.umn.cs.csci3081w.game.pattern.observer.interfaces.EntitySubject;
import edu.umn.cs.csci3081w.lab.api.observer.Subject;
import edu.umn.cs.csci3081w.game.util.Vector2D;
import edu.umn.cs.csci3081w.lab.solution.DamageBoosterCollectedSubject;
import edu.umn.cs.csci3081w.lab.solution.DamageBoosterDecorator;

import java.awt.*;
import java.util.Random;

public class DamageBoosterSystem {
    private final static int MAX_BOOSTER = 5;

    private boolean hasCollectedBooster;
    private int amountOfBoostersCollected;
    private final World world;

    private final DamageBoosterCollectedSubject subject;

    public DamageBoosterSystem(World world, Subject<Integer> waveSubject, EntitySubject collisionSubject) {
        hasCollectedBooster = true;
        amountOfBoostersCollected = 0;
        this.world = world;

        waveSubject.attach(this::onWaveStart);
        collisionSubject.attach(LivingEntity.class, DamageBoosterEntity.class, this::onEntityCollideBooster);
        collisionSubject.attach(PlayerEntity.class, ZombieEntity.class, this::onPlayerCollideZombie);

        subject = new DamageBoosterCollectedSubject();
    }

    private void onWaveStart(Integer wave) {
        Random random = new Random();
        Rectangle worldSize = world.getWorldSize();
        if(amountOfBoostersCollected < MAX_BOOSTER && hasCollectedBooster) {
            int boostOffset = World.TILE_SIZE;
            int boostX = random.nextInt(boostOffset, (int) (worldSize.getWidth() - boostOffset));
            int boostY = random.nextInt(boostOffset, (int) (worldSize.getHeight() - boostOffset));
            world.getEntityManager().spawnEntity("damageBooster", new Vector2D(boostX, boostY));
            hasCollectedBooster = false;
        }
    }

    // On collide with damage booster item
    private void onEntityCollideBooster(LivingEntity livingEntity, DamageBoosterEntity damageBooster) {
        if(!(livingEntity instanceof ItemHolder itemHolder)) {
            return;
        }

        Item hand = itemHolder.itemBeingHeld();
        if(hand == null) {
            return;
        }

        ItemEntity item = itemHolder.dropHeldItem();
        // TODO Task 3. What do we add here?
        itemHolder.placeItemInHand(new DamageBoosterDecorator(hand));

        world.getEntityManager().despawnEntity(item);
        world.getEntityManager().despawnEntity(damageBooster);
        amountOfBoostersCollected++;
        hasCollectedBooster = true;

        // TODO Task 4. What do we add here?
        subject.setState(amountOfBoostersCollected);
        subject.notifyObservers();
    }

    private void onPlayerCollideZombie(PlayerEntity player, ZombieEntity zombie) {
        Item held = player.itemBeingHeld();
        if(held == null) {
            return;
        }

        int cooldown = player.getCooldown();
        // Removes one booster level
        if((cooldown == 0 || cooldown == LivingEntity.STARTING_ENTITY_COOLDOWN)
                && held instanceof ItemDecorator itemDecorator) {
            ItemEntity item = player.dropHeldItem();
            world.getEntityManager().despawnEntity(item);
            player.placeItemInHand(itemDecorator.getItem());
            // Implicitly collected will be > 0
            amountOfBoostersCollected--;

            // TODO Task 4. What do we add here?
            subject.setState(amountOfBoostersCollected);
            subject.notifyObservers();
        }
    }

    public Subject<Integer> getSubject() {
        return this.subject;
    }
}
