package edu.umn.cs.csci3081w.lab.api.observer;

@FunctionalInterface
public interface Observer<T> {
    void update(T data);
}
