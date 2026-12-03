package edu.umn.cs.csci3081w.lab.solution;

import edu.umn.cs.csci3081w.lab.api.observer.Observer;
import edu.umn.cs.csci3081w.lab.api.observer.Subject;

import java.util.ArrayList;

public class DamageBoosterCollectedSubject implements Subject<Integer> {
    private final ArrayList<Observer<Integer>> observers = new ArrayList<>();
    private int state;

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
            o.update(state);
        }
    }

    public void setState(int boostersCollected) {
        this.state = boostersCollected;
    }
}
