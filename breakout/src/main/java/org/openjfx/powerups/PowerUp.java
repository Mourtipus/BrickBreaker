package org.openjfx.powerups;

import javafx.scene.canvas.GraphicsContext;

import org.openjfx.gamecore.*;
import org.openjfx.Window;

public abstract class PowerUp {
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
        if (active) {
            draw(gc); // Appelle la méthode pour dessiner le power-up
        }
    }

    protected abstract void draw(GraphicsContext gc);

    public abstract void applyEffect(Racket racket); // Méthode abstraite pour appliquer l'effet au racket

    public abstract void applyEffect(Ball ball);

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

    public boolean isOutOfScreen() {
        return getyPos() > Window.height; // Si le power-up est en bas de l'écran
    }

}
