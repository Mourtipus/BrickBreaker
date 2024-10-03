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
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private boolean[][] bricks = new boolean[brickRows][brickCols];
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
                if (bricks[i][j]) {
                    double brickX = j * (brickWidth + 5);
                    double brickY = i * (brickHeight + 5);
                    gc.setFill(Color.BLUE);
                    gc.fillRect(brickX, brickY, brickWidth, brickHeight);
                }
            }
        }
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j]) {
                    double brickX = j * (brickWidth + 5);
                    double brickY = i * (brickHeight + 5);
        
                    if (ball.getxPos() + ball.getSize() >= brickX &&
                        ball.getxPos() <= brickX + brickWidth &&
                        ball.getyPos() + ball.getSize() >= brickY &&
                        ball.getyPos() <= brickY + brickHeight) {
        
                        ball.invertDirectionY(); 
                        bricks[i][j] = false; 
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
        
        if (ball.getyPos() > racket.getyPos())
            {
                over = true;
                for (int i = 0; i < brickRows; i++) {
                    for (int j = 0; j < brickCols; j++) {
                        bricks[i][j] = true; // Toutes les briques sont présentes au début
                    }
                }
                score = 0;
            }

        
        gc.setFill(Color.WHITE);
        gc.fillOval(ball.getxPos(), ball.getyPos(), ball.getSize(), ball.getSize());
        
		gc.fillRect(racket.getxPos() - racket.getWidth()/2, racket.getyPos() - racket.getHeight()/2, racket.getWidth(), racket.getHeight());
    }

    public void createBricks() {

        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = true; // Toutes les briques sont présentes au début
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
}
