package edu.umn.cs.csci3081w.lab.solution;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.DamageBoosterEntity;
import edu.umn.cs.csci3081w.game.entity.Entity;
import edu.umn.cs.csci3081w.game.entity.PlayerEntity;
import edu.umn.cs.csci3081w.game.entity.ZombieEntity;
import edu.umn.cs.csci3081w.lab.api.factory.EntityFactory;

public class BasicEntityFactory implements EntityFactory {
    @Override
    public Entity create(String type, World world) {
        switch (type) {
            case "player": return new PlayerEntity(world);
            case "zombie": return new ZombieEntity(world);
            case "damageBooster": return new DamageBoosterEntity(world);
        }

        throw new RuntimeException("Invalid Type: " + type);
    }
}
