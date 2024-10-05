package org.openjfx;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


public class WidthBuffBrick extends Brick{
    public WidthBuffBrick(double x, double y, double brickWidth, double brickHeight){
        super(x,y,brickWidth,brickHeight);
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!isDestroyed()) {
            gc.setFill(Color.GREEN); // une couleur diff pour voir si ça marche bien
            gc.fillRect(getX(), getY(), getWidth(), getHeight());
        }
    }

    public void destroy() {
        super.destroy();
        //WidthPowerUp(); il faudra créer le power up pour le lâcher après la destruction
    }


}