package edu.umn.cs.csci3081w.game.pattern.observer.implementation.wave;

import edu.umn.cs.csci3081w.lab.api.observer.Observer;
import edu.umn.cs.csci3081w.lab.api.observer.Subject;

import java.util.ArrayList;
import java.util.List;

public class StartOfWaveSubject implements Subject<Integer> {
    private final List<Observer<Integer>> observers = new ArrayList<>();
    int wave = 0;

    @Override
    public void attach(Observer<Integer> o) {
        observers.add(o);
    }

    @Override
    public void detach(Observer<Integer> o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for(Observer<Integer> o : observers) {
            o.update(wave);
        }
    }

    public void setWave(int wave) {
        this.wave = wave;
    }
}
