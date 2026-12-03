package edu.umn.cs.csci3081w.game.pattern.factory.item;

import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.game.item.SwordItem;

public class BasicItemFactory implements ItemFactory {
    @Override
    public Item create(String type) {
        return switch (type) {
            case "sword" -> new SwordItem();
            default -> throw new IllegalArgumentException("Invalid Item Type: " + type);
        };
    }
}
