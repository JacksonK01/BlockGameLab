package edu.umn.cs.csci3081w.game.item;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.LivingEntity;
import edu.umn.cs.csci3081w.game.util.Vector2D;
import javax.annotation.Nullable;

import java.awt.*;

public abstract class Item {
    protected final int damage;

    public Item(int damage) {
        this.damage = damage;
    }

    public int getDamage() {
        return this.damage;
    }

    //Passes self in to account for decorators
    public abstract void tick(float dt, Item self, LivingEntity itemHolder, World world);
    //Not guaranteed an item holder due to Item Entities
    public abstract void renderItem(Graphics2D g2, @Nullable LivingEntity itemHolder, Vector2D pos);
    public abstract void onInteract(LivingEntity itemHolder);
    public abstract void onDrop(LivingEntity itemHolder);
    public abstract void onItemPickup(LivingEntity itemHolder);
}
