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

    public Fireball(double xPos, double yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public void move() {
        // déplace la fireball vers le haut
        yPos -= 5;
        if (yPos < 0) {
            deactivate(); // désactive si elle sort de l'écran
        }
    }

    public void render(GraphicsContext gc) {
        if (active) {
            gc.setFill(Color.RED); // couleur de la fireball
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
        active = false; // desactive la fireball
    }

    public boolean isActive() {
        return active;
    }

}
