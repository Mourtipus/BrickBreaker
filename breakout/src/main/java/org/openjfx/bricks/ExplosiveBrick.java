package org.openjfx.bricks;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class ExplosiveBrick extends Brick {
    private int radius; // Rayon d'explosion

    public ExplosiveBrick(double x, double y) {
        super(x, y);
        this.radius = 1;
    }
    public ExplosiveBrick(double x, double y, boolean multi) {
        super(x, y, multi);  // Appel au constructeur de la classe parente (Brick) avec le paramètre multi
        this.radius = 1;  // Définir un rayon par défaut, par exemple 10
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
