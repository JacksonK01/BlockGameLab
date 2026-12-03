package edu.umn.cs.csci3081w.lab.api.decorator;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.LivingEntity;
import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.game.util.Vector2D;

import java.awt.*;

public abstract class ItemDecorator extends Item {
    protected final Item item;

    public ItemDecorator(Item item) {
        super(0);
        this.item = item;
    }

    @Override
    public void tick(float dt, Item self, LivingEntity itemHolder, World world) {
        item.tick(dt, self, itemHolder, world);
    }

    public Item getItem() {
        return this.item;
    }
}
