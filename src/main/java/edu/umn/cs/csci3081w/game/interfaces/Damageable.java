package edu.umn.cs.csci3081w.game.interfaces;

import edu.umn.cs.csci3081w.game.entity.Entity;

public interface Damageable {
    void damage(int amount, Entity source);
    int getHealth();
    int getCooldown();
    void onDeath();
}
