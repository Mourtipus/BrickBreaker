package org.openjfx.powerups;

import org.openjfx.Window;
import org.openjfx.gamecore.*;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class LaserPowerUp extends PowerUp {
    private Game game;
    private GameMulti gamemulti;
    private int duration = 500; // Durée en frames

    public LaserPowerUp(double xPos, double yPos, Game game) {
        super(xPos, yPos);
        this.game = game;
    }

    public LaserPowerUp(double xPos, double yPos, GameMulti game) {
        super(xPos, yPos);
        this.gamemulti = game;
    }

    @Override
    protected void draw(GraphicsContext gc) {
        gc.setFill(Color.GREEN);
        gc.fillRect(getxPos(), getyPos(), 20, 10);
    }

    @Override
    public void applyEffect(Racket racket) {
        racket.activateLaserMode(duration); // Active le mode laser sur la raquette
    }

    @Override
    public void applyEffect(Ball ball) {
        // Aucun effet direct sur les balles
    }
}
