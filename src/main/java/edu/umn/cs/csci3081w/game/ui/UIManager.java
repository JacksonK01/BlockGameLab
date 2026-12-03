package edu.umn.cs.csci3081w.game.ui;

import edu.umn.cs.csci3081w.game.World;
import edu.umn.cs.csci3081w.game.interfaces.Renderable;
import edu.umn.cs.csci3081w.lab.DamageBoosterSystem;
import edu.umn.cs.csci3081w.lab.api.observer.Subject;

import java.awt.*;

public class UIManager implements Renderable {
    private static final int OFFSET = 25;
    private static final int FONT_SIZE = 25;

    private final World world;
    private int currentWave;
    private int boostCollected;

    // TODO for Task 4, delete this attribute
    private final DamageBoosterSystem damageBoosterSystem;

    // TODO for Task 4, change constructor parameters
    public UIManager(World world, Subject<Integer> waveSubject, DamageBoosterSystem damageBoosterSystem) {
        this.world = world;
        this.currentWave = 0;
        this.boostCollected = 0;

        waveSubject.attach((wave) -> {
            currentWave = wave;
        });

        this.damageBoosterSystem = damageBoosterSystem;
    }

    @Override
    public void render(Graphics2D g2) {
        // TODO look at this polling. Do you think UIManager and DamageBoosterSystem should interact like this? Should they know about each other?
        // TODO for task 4, remove this line
        boostCollected = damageBoosterSystem.getAmountOfBoostersCollected();

        g2.setColor(Color.WHITE);
        Font font = new Font("Dialog", Font.PLAIN, FONT_SIZE);
        g2.setFont(font);
        g2.drawString("WAVE: " + currentWave, OFFSET, OFFSET);
        g2.drawString("DAMAGE BOOSTERS: " + boostCollected, OFFSET, OFFSET + FONT_SIZE);

        //Source: https://stackoverflow.com/questions/27706197/how-can-i-center-graphics-drawstring-in-java
        if(world.isGameOver()) {
            int fontSize = FONT_SIZE * 2;
            Font gameOverFont = new Font("Dialog", Font.PLAIN, fontSize);
            g2.setFont(gameOverFont);
            FontMetrics metrics = g2.getFontMetrics(gameOverFont);
            String gameOver = "GAME OVER";
            Rectangle worldSize = world.getWorldSize();
            int x = (int) ((worldSize.getWidth() / 2) - ((double) metrics.stringWidth(gameOver) / 2));
            int y = (int) (worldSize.getHeight() / 2);
            g2.drawString(gameOver, x, y);
        }
    }
}
