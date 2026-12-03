package edu.umn.cs.csci3081w.game.entity;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.item.Item;

import javax.annotation.Nullable;
import java.awt.*;

public class ItemEntity extends Entity {
    static private final int ITEM_ENTITY_HITBOX_SIZE = World.TILE_SIZE;

    private Item item;

    public ItemEntity(World world) {
        super(world, Color.WHITE, ITEM_ENTITY_HITBOX_SIZE, ITEM_ENTITY_HITBOX_SIZE);
        this.hasCollision = false;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    @Nullable
    public Item getItem() {
        return item;
    }

    public void render(Graphics2D g2) {
        if(item == null) {
            return;
        }

        this.item.renderItem(g2, null, getPos());
    }
}
