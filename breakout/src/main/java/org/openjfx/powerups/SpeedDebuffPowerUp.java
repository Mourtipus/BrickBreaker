package org.openjfx.powerups;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


import org.openjfx.gamecore.*;


public class SpeedDebuffPowerUp extends PowerUp {
    private static final double Reduction = 10000; // Valeur à diminuer de la vitesse de la balle

    public SpeedDebuffPowerUp(double xPos, double yPos) {
        super(xPos, yPos);
    }

    @Override
    protected void draw(GraphicsContext gc) {
        gc.setFill(Color.RED); // Couleur pour ce power-up
        gc.fillRect(getxPos(), getyPos(), 20, 10); // Dessiner le power-up
    }

    @Override
    public void applyEffect(Ball ball) {
        // Ralentir la vitesse de la balle
        double newXSpeed = ball.getxSpeed() - Reduction;
        double newYSpeed = ball.getySpeed() - Reduction; // Vous pouvez aussi ralentir Y si souhaité
        ball.setxSpeed(Math.max(newXSpeed, 0)); // Assurez-vous que la vitesse ne soit pas négative
        ball.setySpeed(Math.max(newYSpeed, 0)); // Assurez-vous que la vitesse ne soit pas négative
        deactivate(); // Désactive le power-up après utilisation

    }

    @Override
    public void applyEffect(Racket racket) {
        // pas d'effet sur la raquette

    }
}
