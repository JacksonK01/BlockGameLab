package edu.umn.cs.csci3081w.lab.api.strategy;

import edu.umn.cs.csci3081w.game.interfaces.Spawner;

import java.awt.*;

public interface WaveSpawnerStrategy {
    void spawnWave(Spawner spawner, Rectangle boundaries, int wave);
}
