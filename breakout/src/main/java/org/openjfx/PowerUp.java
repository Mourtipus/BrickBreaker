package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class PowerUp {
    private double xPos;
    private double yPos;
    private double ySpeed = 2; // la vitesse a laquelle le powerup tombe
    private int width = 20;
    private int height = 10;
    private boolean active = false; // si le powerup est actif ou non

    public PowerUp(double xPos, double yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public void fall() {
        if (active) {
            yPos += ySpeed; // Chute vers le bas
        }
    }

    public void render(GraphicsContext gc) {
        if (active) { // on dessine la boule qui tombe seulement si la brique a ete cassé et donc
                      // power up activé
            gc.setFill(Color.BLUE); // Couleur du power-up
            gc.fillRect(xPos, yPos, width, height); // Dessiner le power-up
        }
    }

    public boolean ToucherRaquette(Racket racket) { // methode qui permet de determiner si la raquette est rentrer en
                                                    // contact avec la balle
        return active && // Vérifier si le power-up est actif
                yPos + height >= racket.getyPos() - racket.getHeight() / 2 &&
                xPos + width >= racket.getxPos() - racket.getWidth() / 2 &&
                xPos <= racket.getxPos() + racket.getWidth() / 2;
    }

    public void deactivate() {
        active = false; // Désactive le power-up lorsqu'il est récupéré
    }

    public void activate() {
        active = true; // Active le power-up
    }

    public boolean isActive() {
        return active;
    }

    public double getxPos() {
        return xPos;
    }

    public double getyPos() {
        return yPos;
    }
}
