package edu.umn.cs.csci3081w.game.entity;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.input.KeyHandler;
import edu.umn.cs.csci3081w.game.interfaces.ItemHolder;
import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.game.util.Vector2D;

import javax.annotation.Nullable;
import java.awt.*;

public class PlayerEntity extends LivingEntity implements ItemHolder {
    //Current active item
    private Item hand;

    public PlayerEntity(World world) {
        super(world, Color.CYAN, World.TILE_SIZE, World.TILE_SIZE);
        this.speed = 200;
    }

    @Override
    public void tick(float delta) {
        super.tick(delta);
        KeyHandler keyHandler = world.getKeyHandler();

        if (keyHandler.isUpPressed()) {
            this.y -= speed * delta;
            this.lookVec = new Vector2D(0, -1);
        }
        else if (keyHandler.isDownPressed()) {
            this.y += speed * delta;
            this.lookVec = new Vector2D(0, 1);
        }
        else if (keyHandler.isRightPressed()) {
            this.x += speed * delta;
            this.lookVec = new Vector2D(1, 0);
        }
        else if (keyHandler.isLeftPressed()) {
            this.x -= speed * delta;
            this.lookVec = new Vector2D(-1, 0);
        }

        if(hand == null) {
            return;
        }

        if(keyHandler.wasInteractJustPressed()) {
            hand.onInteract(this);
        }

        hand.tick(delta, hand, this, world);
    }

    @Override
    public void render(Graphics2D g2) {
        super.render(g2);
        if(hand != null) {
            hand.renderItem(g2, this, getPos());
        }
    }

    @Override
    public void placeItemInHand(Item toHold) {
        if(this.hand != null) {
            dropHeldItem();
        }
        this.hand = toHold;
    }

    @Override
    @Nullable
    public Item itemBeingHeld() {
        return hand;
    }

    @Override
    @Nullable
    public ItemEntity dropHeldItem() {
        if(itemBeingHeld() == null) {
            return null;
        }
        hand.onDrop(this);
        Rectangle rectangle = getBoundingBox();
        Vector2D offset = new Vector2D(rectangle.getWidth() * lookVec.getX(), rectangle.getHeight() * lookVec.getY());
        ItemEntity item = world.setItem(hand, getPos().add(offset.flip()));
        hand = null;
        return item;
    }

    @Override
    public void onDeath() {
        super.onDeath();
        dropHeldItem();
    }
}
