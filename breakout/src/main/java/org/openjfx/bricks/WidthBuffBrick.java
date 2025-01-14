package org.openjfx.bricks;

import org.openjfx.powerups.PowerUp;
import org.openjfx.powerups.WidthBuffPowerUp;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class WidthBuffBrick extends Brick {
    private PowerUp powerUp;
    private Image brickImage;

    public WidthBuffBrick(double x, double y) {
        super(x, y);
        this.powerUp = new WidthBuffPowerUp(x + (brickWidth / 2) - 10, y + (brickHeight / 2) - 5); // on crée un powerup
        try{
            this.brickImage = new Image("org/openjfx/image/brique4.jpg");
        }catch (Exception e) {
            System.err.println("Erreur lors du chargement de l'image de fond: " + e.getMessage());
        }
    }
    public WidthBuffBrick(double x, double y,boolean multi) {
        super(x, y,multi);

        this.powerUp = new WidthBuffPowerUp(x + (brickWidth / 2) - 10, y + (brickHeight / 2) - 5); // on crée un powerup
        try{
            this.brickImage = new Image("org/openjfx/image/brique4.jpg");
        }catch (Exception e) {
            System.err.println("Erreur lors du chargement de l'image de fond: " + e.getMessage());
        }

    }

    @Override
    public void render(GraphicsContext gc) {
        if (!isDestroyed()) {
            gc.drawImage(brickImage, getX(), getY(), brickWidth, brickHeight);
        } else {
            //
            if (powerUp.isActive()) { // on verifie si le power up est actif ce qui devrait être le cas avec destroy
                powerUp.render(gc); // ce qui dessine le powerup
            }
        }
    }

    @Override
    public void destroy() {
        super.destroy(); // appel destroy de la classe brick
        powerUp.activate(); // Activer le PowerUp lorsqu'il est créé
    }

    public PowerUp getPowerUp() { // getter
        return powerUp;
    }
}
