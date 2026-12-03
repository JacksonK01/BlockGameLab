package edu.umn.cs.csci3081w.game.entity;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.item.Item;
import edu.umn.cs.csci3081w.game.util.Vector2D;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class DamageBoosterEntity extends Entity {
    private final BufferedImage sprite;

    public DamageBoosterEntity(World world) {
        super(world, Color.WHITE, World.TILE_SIZE, World.TILE_SIZE);
        try {
            sprite = ImageIO.read(Objects.requireNonNull(Item.class.getResourceAsStream("/textures/entities/upgrade.png")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.hasCollision = false;
    }

    @Override
    public void render(Graphics2D g2) {
        Vector2D pos = getPos();
        g2.drawImage(sprite, (int) pos.getX(), (int) pos.getY(), sprite.getWidth(), sprite.getHeight(), null);
    }
}
