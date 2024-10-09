package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Brick {
    private double x;
    private double y;
    private double brickWidth;
    private double brickHeight;
    private boolean destroyed = false; // État de destruction de la brique

    public Brick(double x, double y, double brickWidth, double brickHeight) {
        this.x = x;
        this.y = y;
        this.brickWidth = brickWidth;
        this.brickHeight = brickHeight;
    }

    public void render(GraphicsContext gc) {
        if (!destroyed) {
            gc.setFill(Color.BLUE); // couleur de la brique
            gc.fillRect(x, y, brickWidth, brickHeight); // dessiner la brique
        }
    }

    public void destroy() {
        destroyed = true;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return brickWidth;
    }

    public double getHeight() {
        return brickHeight;
    }
}
