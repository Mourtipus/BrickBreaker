package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class ExplosiveBrick extends Brick {
    private int radius; // Rayon d'explosion

    public ExplosiveBrick(double x, double y, int radius) {
        super(x, y);
        this.radius = radius;
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!isDestroyed()) {
            gc.setFill(Color.RED); 
            gc.fillRect(getX(), getY(), getWidth(), getHeight());
        }
    }

    @Override
    public void destroy() {
        super.destroy();
        
    }

    public int getRadius() {
        return radius;
    }
}
