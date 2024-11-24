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
                ball.getxPos() <= this.xPos + this.width / 2 &&
                ball.getyPos() <= this.yPos + this.height / 2;
    }

    /**
     * @return vrai si la balle est positionnée au dessus du milieu de la raquette
     */
    public boolean isBallOnTop(Ball ball) {
        return ball.getyPos()+ball.getSize()<yPos;
    }
    public boolean isBallOnLeft(Ball ball) {
        return ball.getxPos()+ball.getSize()<xPos;
    }
    public boolean isBallOnRight(Ball ball) {
        return ball.getxPos()>xPos;
    }

    public void placeBallOnTop(Ball ball) {
        ball.setyPos(yPos-height/2-ball.getSize());
    }
    public void placeBallOnLeft(Ball ball) {
        ball.setxPos(xPos-width/2-ball.getSize());
    }
    public void placeBallOnRight(Ball ball) {
        ball.setxPos(xPos+width/2+ball.getSize());
    }

    /** Renvoie la balle avec une direction horizontale spécifique selon où elle tape la raquette.
     *  Par exemple si la elle tape l'extremité droite, la balle partira plus a droite que si elle l'aurai tapée au milieu
     */
    public void bounceBall(Ball ball) {
        ball.invertDirectionY();

        double racketCenterX = width/2;
        // position de la balle par rapport au centre de la raquette
        double ballRelativeX = ball.getxPos()-this.xPos; 
        
        ball.setDirectionX((ballRelativeX/racketCenterX)*ball.getxSpeed());
    }

    /** Methode qui détermine si la raquette dépasse l'écran sur le coté gauche */
    public boolean exceedsLeftBorder() {
        return xPos-this.getMiddle() <= 0;
    }

    public boolean exceedsRightBorder() {
        return xPos+this.getMiddle() >= Window.width;
    }

    /** Positionne la raquette sur la bordure gauche de l'écran */
    public void setToLeftBorder() {
        xPos = width/2;    
    }

    /** Positionne la raquette sur la bordure droite de l'écran */
    public void setToRightBorder() {
        xPos = Window.width-this.getMiddle();
    }

    public double getMiddle() {
        return width/2;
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

    public void setHeight(int height) {
        this.height = height;
    }

}
