package edu.umn.cs.csci3081w.lab.api.factory;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.Entity;

public interface EntityFactory {
    Entity create(String type, World world);
}
