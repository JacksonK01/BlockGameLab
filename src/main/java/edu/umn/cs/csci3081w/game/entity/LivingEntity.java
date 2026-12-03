package edu.umn.cs.csci3081w.game.entity;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.interfaces.Damageable;
import edu.umn.cs.csci3081w.game.util.Vector2D;

import javax.annotation.Nullable;
import java.awt.*;

public abstract class LivingEntity extends Entity implements Damageable {
    public static final int MAX_HEALTH = 20;
    public static final int STARTING_ENTITY_COOLDOWN = 15;
    private static final int FONT_SIZE_DAMAGE_PARTICLE = 40;

    protected int health;
    protected int cooldown;
    protected Vector2D lookVec;
    protected int speed;
    protected boolean isHostile;

    //For drawing damage
    protected int lastDamagedAmount;

    public LivingEntity(World world, Color color, double width, double height) {
        super(world, color, width, height);
        this.health = MAX_HEALTH;
        this.cooldown = 0;
        this.lookVec = new Vector2D(0, 0);
        this.speed = 0;
        this.lastDamagedAmount = 0;
        this.isHostile = false;
    }

    @Override
    public void damage(int damage, @Nullable Entity source) {
        if(damage == 0) {
            return;
        }

        if(cooldown <= 0) {
            this.cooldown = STARTING_ENTITY_COOLDOWN;
            this.health -= damage;
            this.lastDamagedAmount = damage;
        }
    }

    @Override
    public void tick(float delta) {
        super.tick(delta);
        if(cooldown > 0) {
            cooldown--;
        }

        if(this.health <= 0) {
            onDeath();
        }
    }


    @Override
    public int getHealth() {
        return this.health;
    }

    @Override
    public int getCooldown() {
        return this.cooldown;
    }

    @Override
    public void onDeath() {
        world.getEntityManager().despawnEntity(this);
    }

    @Override
    public void render(Graphics2D g2) {
        super.render(g2);

        g2.setColor(Color.GRAY);
        int height = 20;
        int width = (int) hitbox.getWidth();
        int y = (int) this.y + (int) hitbox.getHeight() + 6;
        g2.fillRect((int) this.x, y, width, height);

        g2.setColor(Color.GREEN);
        int barWidth = width * health / MAX_HEALTH;
        g2.fillRect((int) this.x, y, barWidth, height);

        // Draws a damage particle representing the damage taken
        if(cooldown > 0) {
            g2.setFont(new Font("Dialog", Font.PLAIN, (int) (FONT_SIZE_DAMAGE_PARTICLE * ((double) cooldown / (double) STARTING_ENTITY_COOLDOWN))));
            g2.setColor(Color.RED);
            g2.drawString(Integer.toString(lastDamagedAmount), (int) (this.x + (double) width / 2), (int) this.y + ((int) hitbox.getHeight() / 3));
        }
    }

    public Vector2D getLookVec() {
        return this.lookVec;
    }

    public boolean isHostile() {
        return this.isHostile;
    }
}
