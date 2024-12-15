package org.openjfx.bricks;
import java.util.Random;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;


public class HardBrick extends Brick {

    private Random random = new Random();
    private int life;
    private Image brickImage;

    public HardBrick(double x, double y) {
        super(x, y);
        this.life = random.nextInt(3)+1;
        this.brickImage = new Image("org/openjfx/image/brique3.jpg");
    }
    public HardBrick(double x, double y,boolean multi) {
        super(x, y,multi);
        this.life = random.nextInt(3)+1;
        this.brickImage = new Image("org/openjfx/image/brique3.jpg");
    }

    public void render(GraphicsContext gc) {
        if (!isDestroyed()) {
            gc.drawImage(brickImage, getX(), getY(), brickWidth, brickHeight);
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
