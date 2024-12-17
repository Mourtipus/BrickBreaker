package org.openjfx.bricks;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class UnbreakableBrick extends Brick {
    private Image brickImage;

    public UnbreakableBrick(double x, double y) {
        super(x, y);
        this.brickImage = new Image("org/openjfx/image/brique2.jpg");
    }

    public UnbreakableBrick(double x, double y, boolean multi) {
        super(x, y, multi);
        this.brickImage = new Image("org/openjfx/image/brique2.jpg");
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!isDestroyed()) {
            gc.drawImage(brickImage, getX(), getY(), brickWidth, brickHeight);
        }
    }

    @Override
    public void destroy() {
    }

    public void hit() {
    }
}
