package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.awt.datatransfer.FlavorEvent;


/**
 * Classe qui représente une partie de jeu
 */
public class Game {

    private boolean over = false;

  //  private final double brickWidth = 80;
    //private final double brickHeight = 20;
    private Brick[][] bricks;
    private int score = 0;
    private PowerUp currentPowerUp;

    Ball ball = new Ball(Window.width / 2, Window.height / 2);
    Racket racket = new Racket(Window.width / 2., Window.height - 40);

    SaveManager saveManager = new SaveManager(this);

    private Level level;

    // Initialisation de la partie
    public Game(Level level) {
        this.level = level;
        bricks = level.getBricks();
    }

    // Code exécuté plusieurs fois par seconde
    public void run(GraphicsContext gc) {

        gc.fillText("Score: " + score, Window.width / 2, Window.height / 2);

        ball.move();

        // Dessiner et vérifier les collisions des briques
        for (int i = 0; i < bricks.length; i++) {
            for (int j = 0; j < bricks[0].length; j++) {
                Brick brick = bricks[i][j];
                if(brick == null){
                    continue;
                }
                if (!brick.isDestroyed()) {
                    brick.render(gc); // Dessiner la brique
                }

                // Vérifier la collision entre la balle et la brique
                if (!brick.isDestroyed() && ball.isCollidingBrick(brick)) {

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

        if (ball.exceedsLeftOrRightBorder()) {
            ball.invertDirectionX();
        }

        if (ball.exceedsTopBorder()) {
            ball.invertDirectionY();
        }

        if (ball.exceedsBottomBorder()) {
            over = true;
        }

        if (racket.isCollidingBall(ball)) {

            if(racket.isBallOnTop(ball)) {
                // on replace bien la balle pour pas qu'elle reste bloqué à l'interieur de la raquette
                racket.placeBallOnTop(ball);
                racket.bounceBall(ball);
            }   
            else if(racket.isBallOnLeft(ball)) {
                racket.placeBallOnLeft(ball);
            } 
            else if(racket.isBallOnRight(ball)) {
                racket.placeBallOnRight(ball);
            }
        }

        if(victoire()){ //quand toutes les briques sont cassées
            over=true;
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
            else if (currentPowerUp.getyPos() > Window.height) { // Si le joueur loupe le power up et qu'il sort de l'ecran
                currentPowerUp.deactivate(); // Désactiver le PowerUp
                currentPowerUp = null; // Réinitialiser le PowerUp
            }
        }

        gc.setFill(Color.WHITE);
        gc.fillOval(ball.getxPos(), ball.getyPos(), ball.getSize(), ball.getSize());

        gc.fillRect(racket.getxPos() - racket.getWidth() / 2, racket.getyPos() - racket.getHeight() / 2,
                racket.getWidth(), racket.getHeight());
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

        // Réinitialiser toutes les briques
        bricks = level.getBricks();

        over = false;
    }
    public int getScore() {
        return score;
    }

    
    public boolean victoire() { //si il n'y a plus de brique = victoire
        boolean flag=true;
        for (int i = 0; i < bricks.length; i++) {
            for (int j = 0; j < bricks[i].length; j++){
                if(bricks[i][j]!=null){
                    if (!bricks[i][j].isDestroyed()) {
                        flag=false;
                        break;
                    }
                    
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

    Level getLevel(){
    return level;
    }
}
