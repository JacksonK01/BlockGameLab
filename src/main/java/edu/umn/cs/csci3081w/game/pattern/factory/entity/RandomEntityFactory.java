package edu.umn.cs.csci3081w.game.pattern.factory.entity;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.DamageBoosterEntity;
import edu.umn.cs.csci3081w.game.entity.Entity;
import edu.umn.cs.csci3081w.game.entity.PlayerEntity;
import edu.umn.cs.csci3081w.game.entity.ZombieEntity;
import edu.umn.cs.csci3081w.lab.api.factory.EntityFactory;

import java.util.Random;

public class RandomEntityFactory implements EntityFactory {

    @Override
    public Entity create(String type, World world) {
        Random random = new Random();
        int randInt = random.nextInt(0, 3);
        return switch (randInt) {
            case 0 -> new PlayerEntity(world);
            case 1 -> new ZombieEntity(world);
            case 2 -> new DamageBoosterEntity(world);
            default -> throw new IllegalArgumentException("Random Factory unable to output entity");
        };
    }
}
