package org.openjfx.bricks;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class UnbreakableBrick extends Brick {

    public UnbreakableBrick(double x, double y) {
        super(x, y);
    }
    public UnbreakableBrick(double x, double y,boolean multi) {
        super(x, y,multi);
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!isDestroyed()) {
            gc.setFill(Color.GRAY); // Couleur pour identifier la brique incassable
            gc.fillRect(getX(), getY(), getWidth(), getHeight());
        }
    }

    @Override
    public void destroy() {
    }

    public void hit() {
    }
}
