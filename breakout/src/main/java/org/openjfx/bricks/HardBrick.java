package org.openjfx.bricks;
import java.util.Random;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


public class HardBrick extends Brick {

    private Random random = new Random();
    private int life;
    public HardBrick(double x, double y) {
        super(x, y);
        this.life = random.nextInt(3)+1;
    }
    public HardBrick(double x, double y,boolean multi) {
        super(x, y,multi);
        this.life = random.nextInt(3)+1;
    }

    public void render(GraphicsContext gc) {
        if (!isDestroyed()) {
            gc.setFill(Color.YELLOW); // Couleur différente pour identifier la brique
            gc.fillRect(getX(), getY(), getWidth(), getHeight());
        }
    }

    public void hit(){
        life--;
        if(life<=0){
            destroy();
        }
    }


    public int getLife(){
        return life;
        
    }



}
