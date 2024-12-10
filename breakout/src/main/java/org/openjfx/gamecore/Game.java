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

    // private final double brickWidth = 80;
    // private final double brickHeight = 20;
    private Brick[][] bricks;
    private int score = 0;
    private PowerUp currentPowerUp;
    private List<Ball> balls = new ArrayList<>(); // liste qui permet de gerer les ball qui seront en plus créee avec le
                                                  // power up
    private List<PowerUp> powerUps = new ArrayList<>(); // liste qui contient l'ensemble des power up qui tombent
    private List<Fireball> fireballs = new ArrayList<>();
    private List<Laser> lasers = new ArrayList<>();
    Ball ball = new Ball(Window.width / 2, Window.height / 2);
    Racket racket = new Racket(Window.width / 2., Window.height - 40);
    SaveManager saveManager = new SaveManager(this);
    Random random = new Random();
    private int frameCounter = 0;

    private Level level;

    // Initialisation de la partie
    public Game(Level level) {
        this.level = level;
        bricks = level.getBricks();
        balls.add(ball);
    }

    // Code exécuté plusieurs fois par seconde
    public void run(GraphicsContext gc) {
        frameCounter++;

        if (racket.isLaserMode()) {
            List<Laser> newLasers = racket.shootLasers(frameCounter);
            if (newLasers != null && !newLasers.isEmpty()) { // Vérifie que les lasers existent
                lasers.addAll(newLasers);
            }
        }

        gc.fillText("Score: " + score, Window.width / 2, Window.height / 2);

        for (Ball b : balls) {
            b.move();

        }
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
                for (Ball b : balls) {
                    if (!brick.isDestroyed() && b.isCollidingBrick(brick)) {
                        // Inverser la direction de la balle en Y et détruire la brique
                        b.invertDirectionY();
                        if (brick instanceof HardBrick) {
                            ((HardBrick) brick).hit();
                        } else if (brick instanceof ExplosiveBrick) {
                            // Détruire la brique et ses voisines
                            ExplosiveBrick explosiveBrick = (ExplosiveBrick) brick;
                            destroyBricksInRadius(i, j, explosiveBrick.getRadius());
                        } else {
                            brick.destroy();
                            score += 10; // augmenter le score
                        }

                        // récupérer le power-up de la brique détruite
                        if (brick instanceof WidthBuffBrick) {
                            PowerUp powerUp = ((WidthBuffBrick) brick).getPowerUp();
                            generateRandomPowerUp(brick.getX() + (Brick.brickWidth / 2) - 10,
                                    brick.getY() + (Brick.brickHeight / 2) - 5);
                        }
                    }
                }
            }
        }

        for (Ball b : balls) {
            if (b.exceedsLeftOrRightBorder()) {
                b.invertDirectionX();
            }

            if (b.exceedsTopBorder()) {
                b.invertDirectionY();
            }

            if (b.exceedsBottomBorder()) {
                balls.remove(b);
                if (balls.isEmpty()) { // si le joueur n'a plus de balle en jeu la partie s'arrete, les balles sont
                                       // stocké par une array list, vide = plus de balle en jeu = game over
                    over = true;
                }
                break;
            }
        }

        for (Ball b : balls) {
            if (racket.isCollidingBall(b)) {
                if (racket.isBallOnTop(b)) {
                    racket.placeBallOnTop(b);
                    racket.bounceBall(b);
                } else if (racket.isBallOnLeft(b)) {
                    racket.placeBallOnLeft(b);
                } else if (racket.isBallOnRight(b)) {
                    racket.placeBallOnRight(b);
                }
            }
        }

        if (victoire()) { // quand toutes les briques sont cassées
            over = true;
        }

        // Gestion de l'application du power up
        for (int i = 0; i < powerUps.size(); i++) {
            PowerUp powerUp = powerUps.get(i);
            powerUp.fall();
            powerUp.render(gc);

            if (powerUp.ToucherRaquette(racket)) {
                powerUp.applyEffect(racket);
                powerUp.applyEffect(ball);
                if (powerUp instanceof FireballPowerUp) {
                    launchFireball(); // Lance un fireball
                }
                powerUp.deactivate();
                powerUps.remove(i); // apres que le joueur ai ramassé le power up il est retiré de la liste
                i--; //
            }
            if (powerUp.isOutOfScreen()) {
                powerUps.remove(i);
                i--; // Réduire l'indice après suppression
            }

        }

        int rayon = 1;

        // Gérer les fireballs
        for (int i = 0; i < fireballs.size(); i++) {
            Fireball fireball = fireballs.get(i);
            fireball.move();
            fireball.render(gc);

            // Vérifier les collisions entre fireball et briques
            for (int row = 0; row < bricks.length; row++) {
                for (int col = 0; col < bricks[row].length; col++) {
                    Brick brick = bricks[row][col];
                    if (brick != null && !brick.isDestroyed() &&
                            fireball.getxPos() + fireball.getSize() >= brick.getX() &&
                            fireball.getxPos() <= brick.getX() + brick.getWidth() &&
                            fireball.getyPos() + fireball.getSize() >= brick.getY() &&
                            fireball.getyPos() <= brick.getY() + brick.getHeight()) {

                        if (brick instanceof WidthBuffBrick) {
                            generateRandomPowerUp(brick.getX() + (Brick.brickWidth / 2) - 10,
                                    brick.getY() + (Brick.brickHeight / 2) - 5);
                        }

                        brick.destroy();
                        score += 10;

                        // Si la brique est une brique explosive, appliquer l'explosion
                        if (brick instanceof ExplosiveBrick) {
                            ExplosiveBrick explosiveBrick = (ExplosiveBrick) brick;
                            destroyBricksInRadius(row, col, explosiveBrick.getRadius());
                        }

                        // Détruire les briques voisines dans le rayon
                        for (int ligne = Math.max(0, row - rayon); ligne <= Math.min(bricks.length - 1,
                                row + rayon); ligne++) {
                            for (int colonne = Math.max(0, col - rayon); colonne <= Math.min(bricks[ligne].length - 1,
                                    col + rayon); colonne++) {
                                Brick briqueAutour = bricks[ligne][colonne];
                                if (briqueAutour != null && !briqueAutour.isDestroyed()) {

                                    if (briqueAutour instanceof WidthBuffBrick) {
                                        generateRandomPowerUp(
                                                briqueAutour.getX() + (Brick.brickWidth / 2) - 10,
                                                briqueAutour.getY() + (Brick.brickHeight / 2) - 5);
                                    }

                                    briqueAutour.destroy();
                                    score += 10;

                                    if (briqueAutour instanceof ExplosiveBrick) {
                                        ExplosiveBrick explosiveAutour = (ExplosiveBrick) briqueAutour;
                                        destroyBricksInRadius(ligne, colonne, explosiveAutour.getRadius());
                                    }
                                }
                            }
                        }

                        // Désactivation de la fireball et suppression
                        fireball.deactivate();
                        fireballs.remove(i);
                        i--; // Réduire l'index car la liste a été modifiée
                        break;
                    }
                }
            }
        }

        // Déplacer et dessiner les lasers
        for (int i = 0; i < lasers.size(); i++) {
            Laser laser = lasers.get(i);
            laser.move();
            laser.render(gc);

            // Vérifier les collisions avec les briques
            for (int row = 0; row < bricks.length; row++) {
                for (int col = 0; col < bricks[row].length; col++) {
                    Brick brick = bricks[row][col];
                    if (brick != null && !brick.isDestroyed() && laser.isCollidingBrick(brick)) {
                        if (brick instanceof WidthBuffBrick) {
                            generateRandomPowerUp(brick.getX() + (Brick.brickWidth / 2) - 10,
                                    brick.getY() + (Brick.brickHeight / 2) - 5);
                        }
                        if (brick instanceof HardBrick) {
                            ((HardBrick) brick).hit();
                        }
                        // Si la brique est une brique explosive, appliquer l'explosion
                        if (brick instanceof ExplosiveBrick) {
                            ExplosiveBrick explosiveBrick = (ExplosiveBrick) brick;
                            destroyBricksInRadius(row, col, explosiveBrick.getRadius());
                        }

                        brick.destroy();
                        score += 10;

                        lasers.remove(i);
                        i--;
                        break;
                    }
                }
            }

            // Retirer les lasers hors écran
            if (laser.isOutOfScreen()) {
                lasers.remove(i);
                i--;
            }
        }

        // Mise à jour de la raquette
        racket.update();

        // Dessiner la balle et la raquette
        for (Ball b : balls) {
            gc.setFill(Color.WHITE);
            gc.fillOval(b.getxPos(), b.getyPos(), b.getSize(), b.getSize());
        }
        gc.fillRect(racket.getxPos() - racket.getWidth() / 2, racket.getyPos() - racket.getHeight() / 2,
                racket.getWidth(), racket.getHeight());
    }

    private void launchFireball() {
        // Crée un nouveau fireball et l'ajoute à la liste
        Fireball fireball = new Fireball(racket.getxPos(), racket.getyPos() - 20); // Position initiale
        fireballs.add(fireball);
    }

    private void generateRandomPowerUp(double xPos, double yPos) {
        int powerUpType = random.nextInt(4);
        PowerUp powerUp = null;

        if (powerUpType == 10) {
            powerUp = new SpeedDebuffPowerUp(xPos, yPos);
        } else if (powerUpType == 11) {

            powerUp = new DoubleBallPowerup(xPos, yPos, this);
        } else if (powerUpType == 12) {
            powerUp = new FireballPowerUp(xPos, yPos, this);
        } else {
            powerUp = new LaserPowerUp(xPos, yPos, this);
        }

        if (powerUp != null) {
            powerUp.activate();
            powerUps.add(powerUp); // Ajouter le power-up à la liste
        }
    }

    private void destroyBricksInRadius(int centerRow, int centerCol, int radius) {
        for (int row = Math.max(0, centerRow - radius); row <= Math.min(bricks.length - 1, centerRow + radius); row++) {
            for (int col = Math.max(0, centerCol - radius); col <= Math.min(bricks[row].length - 1,
                    centerCol + radius); col++) {
                Brick brick = bricks[row][col];
                if (brick != null && !brick.isDestroyed()) {
                    brick.destroy();
                    score += 10;

                    // Vérifier si la brique est une brique spéciale pour générer un power-up
                    if (brick instanceof WidthBuffBrick) {
                        generateRandomPowerUp(
                                brick.getX() + (Brick.brickWidth / 2) - 10,
                                brick.getY() + (Brick.brickHeight / 2) - 5);
                    }

                    // Si la brique est explosive, déclencher son effet d'explosion
                    if (brick instanceof ExplosiveBrick) {
                        ExplosiveBrick explosiveBrick = (ExplosiveBrick) brick;
                        destroyBricksInRadius(row, col, explosiveBrick.getRadius());
                    }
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
        double x = racket.getxPos() + cx; // position de x avec les changemen ts
        if (x > racket.getWidth() / 2 && x < Window.width - racket.getWidth() / 2) { // on regarde si sa depasse pas la
                                                                                     // fenetre
            racket.setxPos(x); // on definit sa nouvelle positio
        }
    }

    public void addBall(Ball ball) {
        balls.add(ball);
    }

}