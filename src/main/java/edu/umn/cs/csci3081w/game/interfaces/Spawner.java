package edu.umn.cs.csci3081w.game.interfaces;

import edu.umn.cs.csci3081w.game.entity.Entity;
import edu.umn.cs.csci3081w.game.entity.ItemEntity;
import edu.umn.cs.csci3081w.game.util.Vector2D;

public interface Spawner {
    Entity spawnEntity(String type, Vector2D pos);
    ItemEntity spawnItem(String type, Vector2D pos);
}
