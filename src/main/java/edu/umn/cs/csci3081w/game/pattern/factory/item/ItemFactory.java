package edu.umn.cs.csci3081w.game.pattern.factory.item;

import edu.umn.cs.csci3081w.game.item.Item;

public interface ItemFactory {
    Item create(String type);
}
