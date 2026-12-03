package edu.umn.cs.csci3081w.game.interfaces;

import edu.umn.cs.csci3081w.game.util.Vector2D;

import java.awt.*;

//For objects findable in the world
public interface Detectable {
    Rectangle getBoundingBox();
    void setPos(Vector2D pos);
    Vector2D getPos();
}
