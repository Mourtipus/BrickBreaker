package org.openjfx.gamecore;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.openjfx.bricks.*;
import org.openjfx.powerups.*;
import org.openjfx.*;
import org.openjfx.soundmanagement.*;
import org.openjfx.level.*;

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
    Ball ball = new Ball(100, 100);
    Racket racket = new Racket(Window.width / 2., Window.height - 40);
    SaveManager saveManager = new SaveManager(this);
    Random random = new Random();
    private int frameCounter = 0;
    private boolean ballLaunched = false;

    private Level level;
    private int levelNumber;
    private String savePath;

    // Initialisation de la partie
    public Game(Level level, int levelNumber, String savePath) {
        this.level = level;
        bricks = level.getBricks();
        balls.add(ball);
        this.levelNumber = levelNumber;
        this.savePath = savePath;
    }

    // Code exécuté plusieurs fois par seconde
    public void run(GraphicsContext gc) {

        try {
            Image brickImage = new Image("org/openjfx/image/bibliojeu.jpg");
            gc.drawImage(brickImage, 0, 0, Window.width, Window.height);
        } catch (Exception e) {
            System.err.println("Erreur lors du chargement de l'image de fond: " + e.getMessage());
        }

        gc.fillText("Score: " + score, Window.width / 2, Window.height / 2);

        for (Ball b : balls) {
            if (ballLaunched) {
                // Si la balle est lancée, elle bouge
                b.move();
            } else {
                // Si la balle n'est pas lancée, elle reste au-dessus de la raquette
                racket.placeBallOnTop(b);
                b.setyPos(b.getyPos() - 1); // Déplace légèrement la balle au-dessus de la raquette
                b.setxPos(racket.getxPos() - b.getSize() / 2);
            }
        }

        frameCounter++;

        if (racket.isLaserMode()) {
            List<Laser> newLasers = racket.shootLasers(frameCounter);
            if (newLasers != null && !newLasers.isEmpty()) { // Vérifie que les lasers existent
                lasers.addAll(newLasers);
            }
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
                        if (brick instanceof UnbreakableBrick) {
                            continue;
                        }

                        if (brick instanceof HardBrick) {
                            HardBrick hardBrick = (HardBrick) brick;
                            hardBrick.hit(); // Réduire la vie de la brique
                            if (hardBrick.getLife() <= 0) { // Vérifier si la vie est à 0
                                brick.destroy(); // Détruire la brique seulement si sa vie est épuisée
                                score += 10; // Augmenter le score seulement lorsque la brique est détruite
                            }
                            Audio.getInstance().playSoundEffect("/musique/pop.mp3");
                        } else if (brick instanceof ExplosiveBrick) {
                            // Détruire la brique et ses voisines
                            ExplosiveBrick explosiveBrick = (ExplosiveBrick) brick;
                            destroyBricksInRadius(i, j, explosiveBrick.getRadius());
                            Audio.getInstance().playSoundEffect("/musique/pop.mp3");
                        } else {
                            brick.destroy();
                            score += 10; // augmenter le score
                            Audio.getInstance().playSoundEffect("/musique/pop.mp3");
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
                    Audio.getInstance().stopMusic();
                    Audio.getInstance().playSoundEffect("/musique/gameover.mp3");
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
            Audio.getInstance().playSoundEffect("/musique/victory.mp3");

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

                        if (brick instanceof UnbreakableBrick) {
                            Audio.getInstance().playSoundEffect("/musique/fire.mp3");
                            fireballs.remove(i); // Supprimer la fireball
                            i--; // Réduire l'index car la liste a été modifiée
                            break; // Sortir de la boucle des briques
                        }

                        if (brick instanceof WidthBuffBrick) {
                            generateRandomPowerUp(brick.getX() + (Brick.brickWidth / 2) - 10,
                                    brick.getY() + (Brick.brickHeight / 2) - 5);
                        }

                        brick.destroy();
                        Audio.getInstance().playSoundEffect("/musique/fire.mp3");
                        score += 10;

                        // Si la brique est une brique explosive, appliquer l'explosion
                        if (brick instanceof ExplosiveBrick) {
                            ExplosiveBrick explosiveBrick = (ExplosiveBrick) brick;
                            destroyBricksInRadius(row, col, explosiveBrick.getRadius());
                        }

                        // Détruire les briques voisines dans le rayon
                        destroyBricksInRadius(row, col, 1);

                        // Désactivation de la fireball et suppression
                        fireball.deactivate();
                        fireballs.remove(i);
                        i--; // Réduire l'index car la liste a été modifiée
                        break;
                    }
                }
            }
        }

        // Dessiner la balle et la raquette
        gc.setFill(Color.WHITE);
        gc.fillOval(ball.getxPos(), ball.getyPos(), ball.getSize(), ball.getSize());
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
                        // Gestion des briques incassables
                        if (brick instanceof UnbreakableBrick) {
                            lasers.remove(i); // Supprimer le laser
                            i--; // Réduire l'index car la liste a été modifiée
                            break; // Arrêter la gestion pour ce laser
                        }

                        // Gestion des briques donnant un buff (ex: largeur)
                        if (brick instanceof WidthBuffBrick) {
                            generateRandomPowerUp(brick.getX() + (Brick.brickWidth / 2) - 10,
                                    brick.getY() + (Brick.brickHeight / 2) - 5);
                        }

                        // Gestion des briques dures (HardBrick)
                        if (brick instanceof HardBrick) {
                            HardBrick hardBrick = (HardBrick) brick;
                            hardBrick.hit(); // Réduire la vie de la brique
                            if (hardBrick.getLife() <= 0) { // Vérifier si la vie est à 0
                                brick.destroy(); // Détruire la brique seulement si sa vie est épuisée
                                score += 10; // Augmenter le score seulement lorsque la brique est détruite
                            }
                            Audio.getInstance().playSoundEffect("/musique/pop.mp3");
                        }

                        // Gestion des briques explosives
                        else if (brick instanceof ExplosiveBrick) {
                            ExplosiveBrick explosiveBrick = (ExplosiveBrick) brick;
                            destroyBricksInRadius(row, col, explosiveBrick.getRadius());
                            Audio.getInstance().playSoundEffect("/musique/pop.mp3");
                        }

                        // Si ce n'est pas une brique spécifique, la détruire directement
                        if (!(brick instanceof HardBrick)) {
                            brick.destroy();
                            score += 10; // Augmenter le score
                            Audio.getInstance().playSoundEffect("/musique/pop.mp3");
                        }

                        // Supprimer le laser après la collision
                        lasers.remove(i);
                        i--; // Réduire l'index car la liste a été modifiée
                        break; // Sortir de la boucle de gestion des collisions pour ce laser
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
        Image brickImage = new Image("org/openjfx/image/raquette.jpg");
        gc.drawImage(brickImage,racket.getxPos() - racket.getWidth() / 2, racket.getyPos() - racket.getHeight() / 2,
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

        if (powerUpType == 0) {
            powerUp = new WidthBuffPowerUp(xPos, yPos);
        } else if (powerUpType == 1) {

            powerUp = new DoubleBallPowerup(xPos, yPos, this);
        } else if (powerUpType == 2) {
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

    public void handleMouseClick(MouseEvent mouseEvent) {
        launchBall();
    }

    public boolean isOver() {
        return over;
    }

    public void setOver(boolean over) {
        this.over = over;

    }

    public void launchBall() {
        ballLaunched = true;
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
                if (bricks[i][j] != null && !bricks[i][j].isDestroyed()
                        && !(bricks[i][j] instanceof UnbreakableBrick)) {
                    flag = false;
                    break;
                }

            }

        }
        return flag;
    }

    public void saveProgression() {
        saveManager.saveProgression(savePath);
    }

    /**
     * Charge une partie depuis un fichier de sauvegarde
     * 
     */
    public void loadProgression() {
        SaveManager.loadProgression(savePath);
    }

    public void createNewProgressionSave(String folderPath, String filename) {
        SaveManager.createNewProgressionSave(folderPath, filename);
    }

    public void saveScore() {
        saveManager.saveScore();
    }

    public Level getLevel() {

        return level;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public void moveRacket(double cx) {
        double x = racket.getxPos() + cx; // position de x avec les changements
        if (x > racket.getWidth() / 2 && x < Window.width - racket.getWidth() / 2) { // on regarde si sa depasse pas la
                                                                                     // fenetre
            racket.setxPos(x); // on definit sa nouvelle positio
        }
    }

    public void addBall(Ball ball) {
        balls.add(ball);
    }

}
