package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/** Classe qui représente une partie de jeu
 * 
 */
public class Game {

    private boolean over = false;
    private final int brickRows = 5;  
    private final int brickCols = 12;  
    private Brick[][] bricks = new Brick[brickRows][brickCols];
    private int score = 0;

    Ball ball = new Ball(Window.width / 2, Window.height / 2);
    Racket racket = new Racket(Window.width / 2., Window.height - 40);
    
    // Initialisation de la partie
    public Game() {
        createBricks();
    }

    // Code executé plusieurs fois par seconde
    public void run(GraphicsContext gc) {

        gc.fillText("Score: " + score, Window.width/2, Window.height/2);
        
        ball.move();

        // collision mur
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j] != null) {
                    double brickX = j * (bricks[i][j].getWidth() + 5);
                    double brickY = i * (bricks[i][j].getHeight()  + 5);
                    gc.setFill(Color.BLUE);
                    gc.fillRect(brickX, brickY, bricks[i][j].getWidth(), bricks[i][j].getHeight());
                }
            }
        }
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j] != null) {
                    double brickX = j * (bricks[i][j].getWidth() + 5);
                    double brickY = i * (bricks[i][j].getHeight() + 5);
        
                    if (ball.getxPos() + ball.getSize() >= brickX &&
                        ball.getxPos() <= brickX + bricks[i][j].getWidth() &&
                        ball.getyPos() + ball.getSize() >= brickY &&
                        ball.getyPos() <= brickY + bricks[i][j].getHeight()) {
        
                        ball.invertDirectionY(); 
                        bricks[i][j] = null; 
                        score += 10; 
                    }
                }
            }
        }
        
        if (ball.getxPos() <= 0 || ball.getxPos() >= Window.width - ball.getSize()) {
            ball.invertDirectionX();
        }
        
        if (ball.getyPos() <= 0) {
            ball.invertDirectionY();
        }
        
        // Si la balle dépasse le bas de l'écran
        if (ball.getyPos() > Window.height) {
            over = true; 
        }

        if (racket.isCollidingBall(ball)) {
            ball.invertDirectionY();
        }
        
        if (ball.getyPos() > racket.getyPos()) {
            over = true;
        }

        if(victoire()){
            over = true; 
        }

        gc.setFill(Color.WHITE);
        gc.fillOval(ball.getxPos(), ball.getyPos(), ball.getSize(), ball.getSize());
        
		gc.fillRect(racket.getxPos() - racket.getWidth()/2, racket.getyPos() - racket.getHeight()/2, racket.getWidth(), racket.getHeight());
    }

    public void createBricks() {

        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = new Brick(); // Toutes les briques sont présentes au début
            }
        }
    }

    public void handleMouseMovementInput(MouseEvent mouseEvent) {
        racket.setxPos(mouseEvent.getX());
    }


    /// Getters et setters
    public boolean isOver() {
        return over;
    }
    public void setOver(boolean over) {
        this.over = over;
    }
    public int getScore() {
        return score;
    }
    public boolean victoire() { //si il n'y a plus de brique = victoire
        boolean flag=true;
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++){
                if (bricks[i][j]!=null) {
                    flag=false;
                    break;
                }
            }
        }
        return flag;
    }
}
