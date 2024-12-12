package org.openjfx.powerups;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


import org.openjfx.bricks.*;
import org.openjfx.powerups.*;
import org.openjfx.*;
import org.openjfx.level.*;
import org.openjfx.gamecore.*;

public class Fireball {
    private double xPos;
    private double yPos;
    private final double size = 10; // Taille de la fireball
    private boolean active = true; // Indique si la fireball est active
    private int destroyedBricks = 0; // Compteur de briques détruites
    private final int maxDestroyedBricks = 3; // Nombre maximum de briques pouvant être détruites

    public Fireball(double xPos, double yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public void move() {
        // Déplace la fireball vers le haut
        yPos -= 5; // Ajuster la vitesse si nécessaire
        if (yPos < 0) {
            deactivate(); // Désactive si elle sort de l'écran
        }
    }

    public void render(GraphicsContext gc) {
        if (active) {
            gc.setFill(Color.RED); // Couleur de la fireball
            gc.fillOval(xPos, yPos, size, size);
        }
    }

    public double getxPos() {
        return xPos;
    }

    public double getyPos() {
        return yPos;
    }

    public double getSize() {
        return size;
    }

    public void deactivate() {
        active = false; // Désactiver la fireball
    }

    public boolean isActive() {
        return active;
    }

    public boolean checkBrickHit(Brick brick) {
        if (!active || destroyedBricks >= maxDestroyedBricks) {
            return false; // Si la fireball n'est pas active ou a déjà détruit 3 briques
        }
        boolean hit = xPos + size >= brick.getX() &&
                xPos <= brick.getX() + brick.getWidth() &&
                yPos + size >= brick.getY() &&
                yPos <= brick.getY() + brick.getHeight();

        if (hit) {
            destroyedBricks++; // Incrémente le compteur de briques détruites
            if (destroyedBricks >= maxDestroyedBricks) {
                deactivate(); // Désactive si on a atteint le maximum
            }
        }
        return hit;
    }

    public int getDestroyedBricks() {
        return destroyedBricks;
    }
}
