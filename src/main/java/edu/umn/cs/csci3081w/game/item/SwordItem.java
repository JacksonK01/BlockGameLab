package edu.umn.cs.csci3081w.game.item;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.entity.LivingEntity;
import edu.umn.cs.csci3081w.game.util.Vector2D;

import javax.annotation.Nullable;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class SwordItem extends Item {
    private static final int MAX_STRIKE_DISTANCE = 50;

    private final BufferedImage sprite;
    private boolean toggleLeft;
    private boolean isStriking;
    private int strikeOffset;
    private int strikeSpeed;

    public SwordItem() {
        super(2);
        try {
            sprite = ImageIO.read(Objects.requireNonNull(Item.class.getResourceAsStream("/textures/items/sword.png")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        this.toggleLeft = false;
        this.isStriking = false;
        this.strikeOffset = 0;
        this.strikeSpeed = 10;
    }

    @Override
    public void tick(float dt, Item self, LivingEntity itemHolder, World world) {
        double lookX = itemHolder.getLookVec().getX();
        if(lookX != 0 && !isStriking) {
            toggleLeft = !(lookX > 0);
        }

        if(strikeOffset < MAX_STRIKE_DISTANCE && isStriking) {
            strikeOffset += strikeSpeed;
        } else {
            isStriking = false;
            strikeOffset = 0;
        }

        int width = sprite.getWidth();
        int height = sprite.getHeight();

        Rectangle box = new Rectangle(width, height);
        Vector2D pos = itemHolder.getPos();
        double x = pos.getX();
        double y = pos.getY();
        if(toggleLeft) {
            box.setLocation((int) ((x - strikeOffset) - itemHolder.getBoundingBox().getWidth()), (int) y);
        } else {
            x = pos.getX() + width;
            box.setLocation((int) (x + strikeOffset), (int) y);
        }

        world.searchAreaEntities(box, (found) -> {
            if(found == itemHolder || !(found instanceof LivingEntity livingEntity)) {
                return;
            }
            int damage = self.getDamage();
            if(isStriking) {
                damage += 1;
            }
            livingEntity.damage(damage, itemHolder);
        });
    }

    @Override
    public void renderItem(Graphics2D g2, @Nullable LivingEntity itemHolder, Vector2D pos) {
        int width = sprite.getWidth();
        int multiplier = 1;
        if(toggleLeft) {
            multiplier = -1;
        }

        double x = pos.getX();
        if(itemHolder != null && !toggleLeft) {
            x += itemHolder.getBoundingBox().getWidth();
        }
        g2.drawImage(sprite, (int) x + (strikeOffset * multiplier), (int) pos.getY(), width * multiplier, sprite.getHeight(), null);
    }

    @Override
    public void onInteract(LivingEntity itemHolder) {
        if(!isStriking) {
            isStriking = true;
            strikeOffset = 0;
        }
    }

    @Override
    public void onDrop(LivingEntity itemHolder) {
        this.toggleLeft = false;
        this.isStriking = false;
        this.strikeOffset = 0;
        this.strikeSpeed = 10;
    }

    @Override
    public void onItemPickup(LivingEntity itemHolder) {

    }
}
