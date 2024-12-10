package org.openjfx.powerups;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


import org.openjfx.gamecore.*;


public class WidthBuffPowerUp extends PowerUp {
    private long activationTime; // Temps d'activation
    private static final long DURATION = 5000; // Durée en millisecondes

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
        racket.setWidth(racket.getWidth() + 100); // Augmente la largeur de la raquette
        activationTime = System.currentTimeMillis(); // Enregistre le temps d'activation
        activate(); // Assurez-vous que le power-up est actif
    }

    public void applyEffect(Ball ball) {
    }

    public void checkDuration(Racket racket) {
        // Vérifie si l'effet doit être rétabli
        if (isActive() && (System.currentTimeMillis() - activationTime >= DURATION)) {
            racket.setWidth(racket.getWidth() - 10); // Rétablit la largeur
            deactivate(); // Désactive le power-up
        }
    }
}
