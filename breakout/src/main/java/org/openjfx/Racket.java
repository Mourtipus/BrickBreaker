package org.openjfx;

public class Racket {

    private int width = 100;
    private int height = 10;
    private double xPos;
    private double yPos;

    public Racket(double xPos, double yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public boolean isCollidingBall(Ball ball) {
        return ball.getyPos() + ball.getSize() >= this.yPos - this.height / 2 &&
                ball.getxPos() + ball.getSize() >= this.xPos - this.width / 2 &&
                ball.getxPos() <= this.xPos + this.width / 2;
    }

    public double getxPos() {
        return xPos;
    }

    public double getyPos() {
        return yPos;
    }

    public void setxPos(double xPos) {
        this.xPos = xPos;
    }

    public void setyPos(double yPos) {
        this.yPos = yPos;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setWidth(int width) {
        this.width = width; // Permet d'ajuster la largeur de la raquette
    }

}
