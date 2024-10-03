package org.openjfx;

public class Ball {
    
    private double xPos;
    private double yPos;
    private int xSpeed = 1;
	private int ySpeed = 1;
    private int size = 10;    

    public Ball(double xPos, double yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public void move() {
        xPos += xSpeed;
        yPos += ySpeed;
    }

    public void invertDirectionX() {
        xSpeed = -xSpeed;
    }    
    public void invertDirectionY() {
        ySpeed = -ySpeed;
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
    public int getxSpeed() {
        return xSpeed;
    }
    public int getySpeed() {
        return ySpeed;
    }
    public int getSize() {
        return size;
    }

}
