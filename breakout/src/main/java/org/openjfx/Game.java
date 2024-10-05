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
<<<<<<< Updated upstream
=======
    private final double brickWidth = 80;
    private final double brickHeight = 20;
>>>>>>> Stashed changes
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

        gc.fillText("Score: " + score, Window.width / 2, Window.height / 2);

        ball.move();

        // Dessiner et vérifier les collisions des briques
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
<<<<<<< Updated upstream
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
=======
                Brick brick = bricks[i][j];
                
                if (!brick.isDestroyed()) {
                    brick.render(gc);  // Dessiner la brique
                }

                // Vérifier la collision entre la balle et la brique dans Game
                if (!brick.isDestroyed() &&
                    ball.getxPos() + ball.getSize() >= brick.getX() &&
                    ball.getxPos() <= brick.getX() + brick.getWidth() &&
                    ball.getyPos() + ball.getSize() >= brick.getY() &&
                    ball.getyPos() <= brick.getY() + brick.getHeight()) {
                    
                    // Inverser la direction de la balle en Y et détruire la brique
                    ball.invertDirectionY();
                    brick.destroy();  
                    score += 10;  // Augmenter le score
>>>>>>> Stashed changes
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
<<<<<<< Updated upstream
=======
            resetGame();  
>>>>>>> Stashed changes
        }

        
        gc.setFill(Color.WHITE);
        gc.fillOval(ball.getxPos(), ball.getyPos(), ball.getSize(), ball.getSize());
        
		gc.fillRect(racket.getxPos() - racket.getWidth()/2, racket.getyPos() - racket.getHeight()/2, racket.getWidth(), racket.getHeight());
    }

    public void createBricks() {

        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
<<<<<<< Updated upstream
                bricks[i][j] = new Brick(); // Toutes les briques sont présentes au début
=======
                double brickX = j * (brickWidth + 5);
                double brickY = i * (brickHeight + 5);
                if (i == 2 && j == 3) {
                    bricks[i][j] = new WidthBuffBrick(brickX, brickY, brickWidth, brickHeight); // àa c'est un test voir si ça marche faudra faire un random pour la création
                } else {
                    bricks[i][j] = new Brick(brickX, brickY, brickWidth, brickHeight); // Briques normales
                }
>>>>>>> Stashed changes
            }
        }
    }

    public void handleMouseMovementInput(MouseEvent mouseEvent) {
        racket.setxPos(mouseEvent.getX());
    }

    public boolean isOver() {
        return over;
    }
    public void setOver(boolean over) {
        this.over = over;
    }

    public void resetGame() {
        // Réinitialiser les positions de la balle et de la raquette
        ball.setxPos(Window.width / 2);
        ball.setyPos(Window.height / 2);
        
        racket.setxPos(Window.width / 2);
    
        score = 0;
    
        // Réinitialiser toutes les briques
        createBricks();
    
        over = false;
    }
    
}
