package edu.umn.cs.csci3081w.lab.api.observer;

public interface Subject<T> {
    void attach(Observer<T> o);
    void detach(Observer<T> o);
    void notifyObservers();
}
