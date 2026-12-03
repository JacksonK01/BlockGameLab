package edu.umn.cs.csci3081w.game.entity;


import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.util.Vector2D;

import javax.annotation.Nullable;
import java.awt.*;
import java.util.Random;

public class ZombieEntity extends LivingEntity {
    private final static int ATTENTION_DEFAULT = 100;
    private final static int SHORT_ATTENTION = 50;

    private Entity toChase;
    private final Random random;
    private int attention;
    private double directionX;
    private double directionY;

    public ZombieEntity(World world) {
        super(world, new Color(150, 255, 150), World.TILE_SIZE, World.TILE_SIZE);
        random = new Random();

        generateRandomDirection();
        attention = random.nextInt(1, SHORT_ATTENTION);
        this.speed = 100;
        this.isHostile = true;
    }

    @Override
    public void tick(float delta) {
        super.tick(delta);

        if(toChase == null) {
            if(attention <= 0) {
                attention = SHORT_ATTENTION + random.nextInt(0, 10);
                generateRandomDirection();
                if(random.nextBoolean()) {
                    int offset = 300;
                    int size = offset * 2;
                    Rectangle area = new Rectangle((int) this.x - offset, (int) this.y - offset, size, size);
                    world.searchAreaEntities(area, (e) -> {
                        if(e instanceof PlayerEntity player) {
                            toChase = player;
                            this.attention = ATTENTION_DEFAULT;
                        }
                    });
                }
            }
        } else {
            Vector2D pos = new Vector2D(x, y);
            Vector2D chasePos = toChase.getPos();
            Vector2D distance = chasePos.subtract(pos).unitNormal2D();
            directionX = distance.getX();
            directionY = distance.getY();
        }

        //Allows zombie to forget target
        if(attention > 0) {
            attention--;
        } else {
            toChase = null;
            generateRandomDirection();
        }

        this.lookVec = new Vector2D(directionX, directionY);
        this.x += speed * delta * directionX;
        this.y += speed * delta * directionY;
    }

    @Override
    public void damage(int amount, @Nullable Entity source) {
        super.damage(amount, source);

        if(source instanceof LivingEntity) {
            attention = ATTENTION_DEFAULT;
            this.toChase = source;
        }
    }

    private void generateRandomDirection() {
        directionX = random.nextInt(-1, 2);
        directionY = random.nextInt(-1, 2);
    }
}
