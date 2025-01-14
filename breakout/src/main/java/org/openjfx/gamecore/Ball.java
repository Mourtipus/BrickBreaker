package org.openjfx.gamecore;

import org.openjfx.*;
import org.openjfx.bricks.*;

public class Ball {

    private double xPos;
    private double yPos;
    private double xSpeed = 5;
    private double ySpeed = 5;
    private int size = 10;

    private double directionX = xSpeed;
    private double directionY = ySpeed;

    public Ball(double xPos, double yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public void move() {
        xPos += directionX;
        yPos += directionY;
    }

    public void invertDirectionX() {
        directionX = -directionX;
    }

    public void invertDirectionY() {
        directionY = -directionY;
    }

    public boolean exceedsLeftOrRightBorder() {
        return xPos <= 0 || xPos >= Window.width - size;
    }

    public boolean exceedsLeftOrRightBorderMulti(){
        return xPos <= 0 || xPos >= Window.width/2 - size;
    }

    public boolean exceedsTopBorder() {
        return yPos <= 0;
    }

    public boolean exceedsBottomBorder() {
        return yPos > Window.height;
    }

    public boolean isCollidingBrick(Brick brick) {

        return xPos + size >= brick.getX() &&
                xPos <= brick.getX() + brick.getWidth() &&
                yPos + size >= brick.getY() &&
                yPos <= brick.getY() + brick.getHeight();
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

    public double getxSpeed() {
        return xSpeed;
    }

    public double getySpeed() {
        return ySpeed;
    }

    public void setxSpeed(double xSpeed) {
        this.xSpeed = xSpeed; // Méthode pour définir la vitesse X
    }

    public void setySpeed(double ySpeed) {
        this.ySpeed = ySpeed; // Méthode pour définir la vitesse Y
    }

    public int getSize() {
        return size;
    }

    public double getDirectionX() {
        return directionX;
    }

    public double getDirectionY() {
        return directionY;
    }

    public void setDirectionX(double directionX) {
        this.directionX = directionX;
    }

    public void setDirectionY(double directionY) {
        this.directionY = directionY;
    }
}
