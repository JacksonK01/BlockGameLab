package edu.umn.cs.csci3081w.lab;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.interfaces.Tickable;
import edu.umn.cs.csci3081w.lab.api.strategy.WaveSpawnerStrategy;
import edu.umn.cs.csci3081w.game.pattern.observer.implementation.wave.StartOfWaveSubject;
import edu.umn.cs.csci3081w.lab.api.observer.Subject;
import edu.umn.cs.csci3081w.game.wave.ZombieWaveStrategy;

public class WaveCoordinator implements Tickable {
    private static final int TIME_BEFORE_WAVE = 100;

    private final World world;
    private WaveSpawnerStrategy waveSpawnerStrategy;
    private StartOfWaveSubject startOfWaveSubject;
    private int timeUntilNextRound;
    private boolean readyForNextWave;
    private int wave;

    public WaveCoordinator(World world) {
        this.world = world;
        this.waveSpawnerStrategy = new ZombieWaveStrategy();
        this.startOfWaveSubject = new StartOfWaveSubject();
        this.timeUntilNextRound = TIME_BEFORE_WAVE;
        this.readyForNextWave = true;
        this.wave = 0;
    }

    @Override
    public void tick(float dt) {
        if(timeUntilNextRound > 0 && readyForNextWave) {
            timeUntilNextRound--;
        } else {
            if(readyForNextWave) {
                wave++;
                readyForNextWave = false;
                timeUntilNextRound = TIME_BEFORE_WAVE;
                waveSpawnerStrategy.spawnWave(world.getEntityManager(), world.getWorldSize(), wave);

                startOfWaveSubject.setWave(wave);
                startOfWaveSubject.notifyObservers();
            }
        }

        if(world.areHostileEntitiesGone() && !readyForNextWave) {
            readyForNextWave = true;
        }
    }

    public Subject<Integer> getStartOfWaveSubject() {
        return this.startOfWaveSubject;
    }
}
