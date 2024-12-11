package org.openjfx.bricks;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Brick {
    private double x;
    private double y;
    public static double brickWidth ;
    public static double brickHeight ;
        private boolean destroyed = false; // État de destruction de la brique
    
        public Brick(double x, double y) {
            this.x = x;
            this.y = y;
            brickWidth = 80.8;
            brickHeight = 20.;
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
        
    }

    public void render(GraphicsContext gc) {
        if (!destroyed) {
            gc.setFill(Color.BLUE); // couleur de la brique
            gc.fillRect(x, y, brickWidth, brickHeight); // dessiner la brique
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
