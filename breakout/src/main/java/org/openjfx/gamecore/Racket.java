package org.openjfx.gamecore;

import org.openjfx.*;
import org.openjfx.powerups.*;

import java.util.ArrayList;
import java.util.List;

public class Racket {

    private int width = 100;
    private int height = 10;
    private double xPos;
    private double yPos;
    private boolean laserMode = false;
    private int laserTimer = 0;
    private int laserCooldown = 40; // Délai en frames entre chaque tir
    private int lastLaserShot = 0;

    public List<Laser> shootLasers(int currentFrame) {
        if (laserMode && (currentFrame - lastLaserShot) >= laserCooldown) {
            List<Laser> lasers = new ArrayList<>();
            lasers.add(new Laser(xPos, yPos - height / 2));
            lastLaserShot = currentFrame; // Met à jour le moment du dernier tir
            return lasers;
        }
        return new ArrayList<>(); // Retourne une liste vide pour éviter un "null"
    }

    public Racket(double xPos, double yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public boolean isCollidingBall(Ball ball) {
        return ball.getyPos() + ball.getSize() >= this.yPos - this.height / 2 &&
                ball.getxPos() + ball.getSize() >= this.xPos - this.width / 2 &&
                ball.getxPos() <= this.xPos + this.width / 2 &&
                ball.getyPos() <= this.yPos + this.height / 2;
    }

    /**
     * @return vrai si la balle est positionnée au dessus du milieu de la raquette
     */
    public boolean isBallOnTop(Ball ball) {
        return ball.getyPos() + ball.getSize() < yPos;
    }

    public boolean isBallOnLeft(Ball ball) {
        return ball.getxPos() + ball.getSize() < xPos;
    }

    public boolean isBallOnRight(Ball ball) {
        return ball.getxPos() > xPos;
    }

    public void placeBallOnTop(Ball ball) {
        ball.setyPos(yPos - height / 2 - ball.getSize());
    }

    public void placeBallOnLeft(Ball ball) {
        ball.setxPos(xPos - width / 2 - ball.getSize());
    }

    public void placeBallOnRight(Ball ball) {
        ball.setxPos(xPos + width / 2 + ball.getSize());
    }

    /**
     * Renvoie la balle avec une direction horizontale spécifique selon où elle tape
     * la raquette.
     * Par exemple si la elle tape l'extremité droite, la balle partira plus a
     * droite que si elle l'aurai tapée au milieu
     */
    public void bounceBall(Ball ball) {
        ball.invertDirectionY();

        double racketCenterX = width / 2;
        // position de la balle par rapport au centre de la raquette
        double ballRelativeX = ball.getxPos() - this.xPos;

        ball.setDirectionX((ballRelativeX / racketCenterX) * ball.getxSpeed());
    }

    public void activateLaserMode(int duration) {
        laserMode = true;
        laserTimer = duration;
    }

    public List<Laser> shootLasers() {
        if (laserMode) {
            List<Laser> lasers = new ArrayList<>();
            lasers.add(new Laser(xPos - width / 4, yPos - height / 2));
            lasers.add(new Laser(xPos + width / 4, yPos - height / 2));
            return lasers;
        }
        return null;
    }

    public void update() {
        if (laserMode && laserTimer > 0) {
            laserTimer--;
        } else {
            laserMode = false;
        }
    }

    /** Methode qui détermine si la raquette dépasse l'écran sur le coté gauche */
    public boolean exceedsLeftBorder() {
        return xPos - this.getMiddle() <= 0;
    }

    public boolean exceedsRightBorder() {
        return xPos + this.getMiddle() >= Window.width;
    }

    /** Positionne la raquette sur la bordure gauche de l'écran */
    public void setToLeftBorder() {
        xPos = width / 2;
    }

    /** Positionne la raquette sur la bordure droite de l'écran */
    public void setToRightBorder() {
        xPos = Window.width - this.getMiddle();
    }

    public double getMiddle() {
        return width / 2;
    }

    public boolean exceedsLeftBorderMulti() {
        return xPos - this.getMiddleMulti() <= 0;
    }

    public boolean exceedsRightBorderMulti() {
        return xPos + this.getMiddleMulti() >= Window.width/2;
    }

    /** Positionne la raquette sur la bordure gauche de l'écran */
    public void setToLeftBorderMulti() {
        xPos = width / 4;
    }

    /** Positionne la raquette sur la bordure droite de l'écran */
    public void setToRightBorderMulti() {
        xPos = Window.width/2 - this.getMiddleMulti();
    }

    public double getMiddleMulti() {
        return width / 4;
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

    public boolean isLaserMode() {
        return laserMode;
    }

    public void setLaserMode(boolean laserMode) {
        this.laserMode = laserMode;
    }

}
