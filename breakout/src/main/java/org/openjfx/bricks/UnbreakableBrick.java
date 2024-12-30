package org.openjfx.bricks;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class UnbreakableBrick extends Brick {
    private Image brickImage;

    public UnbreakableBrick(double x, double y) {
        super(x, y);
        try{
            this.brickImage = new Image("org/openjfx/image/brique2.jpg");
        }catch (Exception e) {
            System.err.println("Erreur lors du chargement de l'image de fond: " + e.getMessage());
        }
    }

    public UnbreakableBrick(double x, double y, boolean multi) {
        super(x, y, multi);
        try{
            this.brickImage = new Image("org/openjfx/image/brique2.jpg");
        }catch (Exception e) {
            System.err.println("Erreur lors du chargement de l'image de fond: " + e.getMessage());
        }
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
