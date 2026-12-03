package edu.umn.cs.csci3081w.lab.solution;

import edu.umd.cs.findbugs.annotations.Nullable;
import edu.umn.cs.csci3081w.game.entity.LivingEntity;
import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.game.util.Vector2D;
import edu.umn.cs.csci3081w.lab.api.decorator.ItemDecorator;

import java.awt.*;

public class DamageBoosterDecorator extends ItemDecorator {
    public DamageBoosterDecorator(Item item) {
        super(item);
    }

    @Override
    public int getDamage() {
        return 1 + item.getDamage();
    }

    @Override
    public void renderItem(Graphics2D g2, @Nullable LivingEntity itemHolder, Vector2D pos) {
        item.renderItem(g2, itemHolder, pos);
    }

    @Override
    public void onInteract(LivingEntity itemHolder) {
        item.onInteract(itemHolder);
    }

    @Override
    public void onDrop(LivingEntity itemHolder) {
        item.onDrop(itemHolder);
    }

    @Override
    public void onItemPickup(LivingEntity itemHolder) {
        item.onItemPickup(itemHolder);
    }
}
