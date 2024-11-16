package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;


/**
 * Classe qui représente une partie de jeu
 */
public class Game {

    private boolean over = false;
    private final int brickRows = 5;
    private final int brickCols = 12;
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private Brick[][] bricks = new Brick[brickRows][brickCols];
    private int score = 0;
    private PowerUp currentPowerUp;

    Ball ball = new Ball(Window.width / 2, Window.height / 2);
    Racket racket = new Racket(Window.width / 2., Window.height - 40);

    SaveManager saveManager = new SaveManager(this);

    // Initialisation de la partie
    public Game() {
        createBricks();
    }

    // Code exécuté plusieurs fois par seconde
    public void run(GraphicsContext gc) {

        gc.fillText("Score: " + score, Window.width / 2, Window.height / 2);

        ball.move();

        // Dessiner et vérifier les collisions des briques
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                Brick brick = bricks[i][j];

                if (!brick.isDestroyed()) {
                    brick.render(gc); // Dessiner la brique
                }

                // Vérifier la collision entre la balle et la brique
                if (!brick.isDestroyed() &&
                        ball.getxPos() + ball.getSize() >= brick.getX() &&
                        ball.getxPos() <= brick.getX() + brick.getWidth() &&
                        ball.getyPos() + ball.getSize() >= brick.getY() &&
                        ball.getyPos() <= brick.getY() + brick.getHeight()) {

                    // Inverser la direction de la balle en Y et détruire la brique
                    ball.invertDirectionY();
                    brick.destroy();
                    score += 10; // Augmenter le score

                    // Récupérer le power-up de la brique détruite
                    if (brick instanceof WidthBuffBrick) {
                        currentPowerUp = ((WidthBuffBrick) brick).getPowerUp();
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
            racket.bounceBall(ball);
        }

        // Gestion du PowerUp qui agrandit la taille de la raquette
        if (currentPowerUp != null) {
            currentPowerUp.fall(); // on fait tomber le powerUp
            currentPowerUp.render(gc); // Rendre le PowerUp

            if (currentPowerUp.ToucherRaquette(racket)) { // si le joueur attrape le powerup
                racket.setWidth(racket.getWidth() + 200); // on augmente la taille de la raquette
                currentPowerUp.deactivate(); // et on desactive le power up
                currentPowerUp = null; // Réinitialiser le PowerUp
            }

            // Si le joueur loupe le power up et qu'il sort de l'ecran
            if (currentPowerUp.getyPos() > Window.height) {
                currentPowerUp.deactivate(); // Désactiver le PowerUp
                currentPowerUp = null; // Réinitialiser le PowerUp
            }
        }

        gc.setFill(Color.WHITE);
        gc.fillOval(ball.getxPos(), ball.getyPos(), ball.getSize(), ball.getSize());

        gc.fillRect(racket.getxPos() - racket.getWidth() / 2, racket.getyPos() - racket.getHeight() / 2,
                racket.getWidth(), racket.getHeight());
    }

    public void createBricks() {

        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                double brickX = j * (brickWidth + 5);
                double brickY = i * (brickHeight + 5);
                if (i == 4 && j == 7) {
                    bricks[i][j] = new WidthBuffBrick(brickX, brickY, brickWidth, brickHeight); // àa c'est un test voir
                                                                                                // si ça marche faudra
                                                                                                // faire un random pour
                                                                                                // la création
                } else {
                    bricks[i][j] = new Brick(brickX, brickY, brickWidth, brickHeight); // Briques normales
                }
            }
        }
    }

    public void handleMouseMovementInput(MouseEvent mouseEvent) {

        racket.setxPos(mouseEvent.getX()); 
        // si la raquette dépasse à gauche, on la replace à la limite
        if(racket.exceedsLeftBorder()) {
            racket.setToLeftBorder();
        }
        if(racket.exceedsRightBorder()) {
            racket.setToRightBorder();
        }
    }

    public boolean isOver() {
        return over;
    }

    public void setOver(boolean over) {
        this.over = over;
    }

    public void resetGame() {
        // Réinitialiser les positions de la balle et de la raquette
        // Ces lignes sont necessaires pour ne pas boucler sur le menu de fin
        ball.setxPos(Window.width / 2);
        ball.setyPos(Window.height / 2);

        racket.setxPos(Window.width / 2);

        over = false;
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

    
    public void saveProgression() {
        saveManager.saveProgression();
    }

    /** Charge une partie depuis un fichier de sauvegarde
     * 
     */
    public void loadProgression() {
        saveManager.loadProgression();
    }

    public void saveScore() {
        saveManager.saveScore();
    }

}
