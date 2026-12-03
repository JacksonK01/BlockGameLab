package edu.umn.cs.csci3081w.game.pattern.observer.interfaces;

import edu.umn.cs.csci3081w.game.entity.Entity;

// Meant for observing any action involving entities.
public interface EntitySubject {
    <A extends Entity, B extends Entity> void attach(Class<A> entityType1, Class<B> entityType2, EntityObserver<A, B> o);
    void detach(EntityObserver<?, ?> o);
    void notifyObservers();
    void setEntities(Entity entity1, Entity entity2);
}
