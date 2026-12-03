package edu.umn.cs.csci3081w.game.pattern.observer.interfaces;

import edu.umn.cs.csci3081w.game.entity.Entity;

@FunctionalInterface
public interface EntityObserver<A extends Entity, B extends Entity>  {
    void update(A entity1, B entity2);
}
