package org.openjfx.bricks;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class ExplosiveBrick extends Brick {
    private int radius; // Rayon d'explosion
    private Image brickImage;

    public ExplosiveBrick(double x, double y) {
        super(x, y);
        this.radius = 1;
        this.brickImage = new Image("org/openjfx/image/brique5.jpg");
    }
    public ExplosiveBrick(double x, double y, boolean multi) {
        super(x, y, multi);  // Appel au constructeur de la classe parente (Brick) avec le paramètre multi
        this.radius = 1;  // Définir un rayon par défaut, par exemple 10
        this.brickImage = new Image("org/openjfx/image/brique5.jpg");
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!isDestroyed()) {
                gc.drawImage(brickImage, getX(), getY(), brickWidth, brickHeight);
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
