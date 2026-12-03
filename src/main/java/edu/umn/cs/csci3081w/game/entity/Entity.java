package edu.umn.cs.csci3081w.game.entity;


import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.interfaces.Detectable;
import edu.umn.cs.csci3081w.game.interfaces.Renderable;
import edu.umn.cs.csci3081w.game.interfaces.Tickable;
import edu.umn.cs.csci3081w.game.util.Vector2D;

import java.awt.*;

public abstract class Entity implements Tickable, Renderable, Detectable {
    protected World world;
    protected double x;
    protected double y;
    protected Color color;
    protected final Rectangle hitbox;
    protected boolean hasCollision;

    public Entity(World world, Color color, double width, double height) {
        this.color = color;
        this.x = 0;
        this.y = 0;
        this.hitbox = new Rectangle((int) x, (int) y, (int) width, (int) height);
        this.world = world;
        this.hasCollision = true;
    }

    @Override
    public void setPos(Vector2D pos) {
        this.x = pos.getX();
        this.y = pos.getY();
        this.hitbox.setLocation((int) this.x, (int) this.y);
    }

    @Override
    public Vector2D getPos() {
        return new Vector2D(x, y);
    }

    @Override
    public Rectangle getBoundingBox() {
        return hitbox;
    }

    @Override
    public void tick(float dt) {
        hitbox.setLocation((int) this.x, (int) this.y);
    }

    @Override
    public void render(Graphics2D g2) {
        g2.setColor(color);
        g2.fill(hitbox);
    }

    //Default true for most entities
    public boolean doesCollide() {
        return this.hasCollision;
    }
}
