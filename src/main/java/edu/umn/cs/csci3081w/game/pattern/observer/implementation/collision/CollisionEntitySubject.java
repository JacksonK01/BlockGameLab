package edu.umn.cs.csci3081w.game.pattern.observer.implementation.collision;

import edu.umn.cs.csci3081w.game.entity.Entity;
import edu.umn.cs.csci3081w.game.pattern.observer.interfaces.EntityObserver;
import edu.umn.cs.csci3081w.game.pattern.observer.interfaces.EntitySubject;

import java.util.ArrayList;
import java.util.List;

public class CollisionEntitySubject implements EntitySubject {
    private final List<Runnable> observers;
    // This secondary list is a parallel list that is only useful for detaching.
    // Only purpose is to store references due to creating a wrapper in attach.
    private final List<EntityObserver<?, ?>> references;
    private Entity a;
    private Entity b;

    public CollisionEntitySubject() {
        observers = new ArrayList<>();
        references = new ArrayList<>();
    }

    @Override
    public <A extends Entity, B extends Entity> void attach(Class<A> typeA, Class<B> typeB, EntityObserver<A, B> o) {
        Runnable observerWrapped = () -> {
            if(typeA.isInstance(a)) {
                if(typeB.isInstance(b)) {
                    o.update(typeA.cast(a), typeB.cast(b));
                    return;
                }
            }

            if(typeA.isInstance(b)) {
                if(typeB.isInstance(a)) {
                    o.update(typeA.cast(b), typeB.cast(a));
                }
            }
        };

        observers.add(observerWrapped);
        references.add(o);
    }

    @Override
    public void detach(EntityObserver<?, ?> o) {
        // Looking for the referenced Observer.
        for(int i = 0; i < observers.size(); i++) {
            EntityObserver<?, ?> reference = references.get(i);
            if(reference == o) {
                observers.remove(i);
                references.remove(i);
                return;
            }
        }
    }

    @Override
    public void notifyObservers() {
        if(a == null || b == null) {
            throw new RuntimeException("Did not set entities");
        }

        for(Runnable runnable : observers) {
            runnable.run();
        }
    }

    @Override
    public void setEntities(Entity entity1, Entity entity2) {
        this.a = entity1;
        this.b = entity2;
    }
}
