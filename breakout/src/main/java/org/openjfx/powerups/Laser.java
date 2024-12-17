package org.openjfx.powerups;

import org.openjfx.bricks.*;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Laser {
    private double xPos;
    private double yPos;
    private double ySpeed = -5; // Vitesse vers le haut
    private int width = 5;
    private int height = 15;

    public Laser(double xPos, double yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public void move() {
        yPos += ySpeed;
    }

    public void render(GraphicsContext gc) {
        gc.setFill(Color.RED);
        gc.fillRect(xPos - width / 2, yPos, width, height);
    }

    public boolean isOutOfScreen() {
        return yPos + height < 0;
    }

    public boolean isCollidingBrick(Brick brick) {
        return xPos + width / 2 >= brick.getX() &&
                xPos - width / 2 <= brick.getX() + brick.getWidth() &&
                yPos <= brick.getY() + brick.getHeight() &&
                yPos + height >= brick.getY();
    }
}
