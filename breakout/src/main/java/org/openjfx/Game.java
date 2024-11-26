package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import java.awt.datatransfer.FlavorEvent;

/**
 * Classe qui représente une partie de jeu
 */
public class Game {

    private boolean over = false;
    private final int brickRows = 5;
    private final int brickCols = 12;

    // private final double brickWidth = 80;
    // private final double brickHeight = 20;
    private Brick[][] bricks;
    private int score = 0;
    private PowerUp currentPowerUp;
    private List<Fireball> fireballs = new ArrayList<>();
    Ball ball = new Ball(Window.width / 2, Window.height / 2);
    Racket racket = new Racket(Window.width / 2., Window.height - 40);
    SaveManager saveManager = new SaveManager(this);
    Random random = new Random();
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
                if (brick == null) {
                    continue;
                }
                if (!brick.isDestroyed()) {
                    brick.render(gc); // Dessiner la brique
                }

                // Vérifier la collision entre la balle et la brique
                if (!brick.isDestroyed() && ball.isCollidingBrick(brick)) {

                    // Inverser la direction de la balle en Y et détruire la brique
                    ball.invertDirectionY();
                    if (brick instanceof HardBrick) {
                        ((HardBrick) brick).hit();
                    } else if (brick instanceof ExplosiveBrick) {
                        // Détruire la brique et ses voisines
                        ExplosiveBrick explosiveBrick = (ExplosiveBrick) brick;
                        destroyBricksInRadius(i, j, explosiveBrick.getRadius());
                    } else {
                        brick.destroy();
                        score += 10; // Augmenter le score

                    }
                    // Récupérer le power-up de la brique détruite
                    if (brick instanceof WidthBuffBrick) {
                        currentPowerUp = ((WidthBuffBrick) brick).getPowerUp();
                        generateRandomPowerUp(brick.getX() + (Brick.brickWidth / 2) - 10,
                                brick.getY() + (Brick.brickHeight / 2) - 5);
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

            if (racket.isBallOnTop(ball)) {
                // on replace bien la balle pour pas qu'elle reste bloqué à l'interieur de la
                // raquette
                racket.placeBallOnTop(ball);
                racket.bounceBall(ball);
            } else if (racket.isBallOnLeft(ball)) {
                racket.placeBallOnLeft(ball);
            } else if (racket.isBallOnRight(ball)) {
                racket.placeBallOnRight(ball);
            }
        }

        if (victoire()) { // quand toutes les briques sont cassées
            over = true;
        }

        // Gestion de l'application du power up
        if (currentPowerUp != null) {
            currentPowerUp.fall();
            currentPowerUp.render(gc);

            if (currentPowerUp.ToucherRaquette(racket)) {
                currentPowerUp.applyEffect(racket);
                currentPowerUp.applyEffect(ball);
                if (currentPowerUp instanceof FireballPowerUp) {
                    launchFireball(); // Lance un fireball
                }
                currentPowerUp.deactivate();
                currentPowerUp = null;
            }

            gc.setFill(Color.WHITE);
            gc.fillOval(ball.getxPos(), ball.getyPos(), ball.getSize(), ball.getSize());

            gc.fillRect(racket.getxPos() - racket.getWidth() / 2, racket.getyPos() - racket.getHeight() / 2,
                    racket.getWidth(), racket.getHeight());
        }

        int rayon = 1;

        // Gérer les fireballs
        for (int i = 0; i < fireballs.size(); i++) {
            Fireball fireball = fireballs.get(i);
            fireball.move();
            fireball.render(gc);

            // Vérifier les collisions entre fireball et briques
            for (int j = 0; j < brickRows; j++) {
                for (int k = 0; k < brickCols; k++) {
                    Brick brick = bricks[j][k];
                    if (!brick.isDestroyed() &&
                            fireball.getxPos() + fireball.getSize() >= brick.getX() &&
                            fireball.getxPos() <= brick.getX() + brick.getWidth() &&
                            fireball.getyPos() + fireball.getSize() >= brick.getY() &&
                            fireball.getyPos() <= brick.getY() + brick.getHeight()) {

                        brick.destroy(); // Détruire la brique
                        score += 10; // Augmenter le score
                        for (int ligne = Math.max(0, j - rayon); ligne <= Math.min(brickRows - 1, j + rayon); ligne++) {
                            for (int col = Math.max(0, k - rayon); col <= Math.min(brickCols - 1, k + rayon); col++) {
                                Brick briqueAutour = bricks[ligne][col];
                                if (!briqueAutour.isDestroyed()) {
                                    briqueAutour.destroy();
                                    score += 10;
                                }
                            }
                        }

                        fireball.deactivate();
                        fireballs.remove(i);
                        i--;
                        break;
                    }
                }
            }
        }

        // Dessiner la balle et la raquette
        gc.setFill(Color.WHITE);
        gc.fillOval(ball.getxPos(), ball.getyPos(), ball.getSize(), ball.getSize());
        gc.fillRect(racket.getxPos() - racket.getWidth() / 2, racket.getyPos() - racket.getHeight() / 2,
                racket.getWidth(), racket.getHeight());
    }

    private void launchFireball() {
        // Crée un nouveau fireball et l'ajoute à la liste
        Fireball fireball = new Fireball(racket.getxPos(), racket.getyPos() - 20); // Position initiale
        fireballs.add(fireball);
    }

    private void generateRandomPowerUp(double xPos, double yPos) {
        int powerUpType = random.nextInt(3);
        if (powerUpType == 0) {
            currentPowerUp = new SpeedDebuffPowerUp(xPos, yPos);
        } else if (powerUpType == 1) {
            currentPowerUp = new WidthBuffPowerUp(xPos, yPos);

        } else {

            currentPowerUp = new FireballPowerUp(xPos, yPos, this);
        }
        currentPowerUp.activate();
    }

    private void destroyBricksInRadius(int centerRow, int centerCol, int radius) {
        for (int row = Math.max(0, centerRow - radius); row <= Math.min(brickRows - 1, centerRow + radius); row++) {
            for (int col = Math.max(0, centerCol - radius); col <= Math.min(brickCols - 1, centerCol + radius); col++) {
                Brick brick = bricks[row][col];
                if (brick != null && !brick.isDestroyed()) {
                    brick.destroy();
                    score += 10;
                }
            }
        }
    }

    public void handleMouseMovementInput(MouseEvent mouseEvent) {

        racket.setxPos(mouseEvent.getX());
        // si la raquette dépasse à gauche, on la replace à la limite
        if (racket.exceedsLeftBorder()) {
            racket.setToLeftBorder();
        }
        if (racket.exceedsRightBorder()) {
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

    public boolean victoire() { // si il n'y a plus de brique = victoire
        boolean flag = true;
        for (int i = 0; i < bricks.length; i++) {
            for (int j = 0; j < bricks[i].length; j++) {
                if (bricks[i][j] != null) {
                    if (!bricks[i][j].isDestroyed()) {
                        flag = false;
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

    /**
     * Charge une partie depuis un fichier de sauvegarde
     * 
     */
    public void loadProgression() {
        saveManager.loadProgression();
    }

    public void saveScore() {
        saveManager.saveScore();
    }

    Level getLevel() {
        return level;
    }

    public void moveRacket(double cx) {
        double x = racket.getxPos() + cx; // position de x avec les changements
        if (x > racket.getWidth() / 2 && x < Window.width - racket.getWidth() / 2) { // on regarde si sa depasse pas la
                                                                                     // fenetre
            racket.setxPos(x); // on definit sa nouvelle positio
        }
    }

}
