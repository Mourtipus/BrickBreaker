package org.openjfx.powerups;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import org.openjfx.gamecore.*;

public class WidthBuffPowerUp extends PowerUp {
    private long activationTime; // temps d'activation
    private static final long DURATION = 5000; // durée en millisecondes

    public WidthBuffPowerUp(double xPos, double yPos) {
        super(xPos, yPos);
    }

    @Override
    protected void draw(GraphicsContext gc) {
        gc.setFill(Color.BLUE);
        gc.fillRect(getxPos(), getyPos(), 20, 10);
    }

    @Override
    public void applyEffect(Racket racket) {
        racket.setWidth(racket.getWidth() + 100); // augmente la largeur de la raquette
        activationTime = System.currentTimeMillis(); // enregistre le temps d'activation
        activate();
    }

    public void applyEffect(Ball ball) {
    }

    public void checkDuration(Racket racket) {

        if (isActive() && (System.currentTimeMillis() - activationTime >= DURATION)) {
            racket.setWidth(racket.getWidth() - 10); // rétablit la largeur
            deactivate(); // désactive le power-up
        }
    }
}
