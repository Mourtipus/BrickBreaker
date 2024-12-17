package org.openjfx.bricks;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;





public class Brick {
    private double x;
    private double y;

    public static double brickWidth ;
    public static double brickHeight ;
    private Image brickImage;
    private boolean destroyed = false; // État de destruction de la brique
    
    public Brick(double x, double y) {
        this.x = x;
        this.y = y;
        brickWidth = 80.8;
        brickHeight = 20.;
        this.brickImage = new Image("org/openjfx/image/brique1.jpg");
    }
    public Brick(double x, double y, boolean multi){
        
        this.x = x;
        this.y = y;
        if(multi){
            brickWidth = 38.1;
            brickHeight = 20.;
        }else{
            brickWidth = 80.8;
            brickHeight = 20.;
        }
        this.brickImage = new Image("org/openjfx/image/brique1.jpg");
        

    }

    public void render(GraphicsContext gc) {
        if (!destroyed) {

            gc.drawImage(brickImage, x, y, brickWidth, brickHeight);

        }
    }

    public void destroy() {
        destroyed = true;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return brickWidth;
    }

    public double getHeight() {
        return brickHeight;
    }
}
