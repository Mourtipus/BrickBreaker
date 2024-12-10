package org.openjfx.powerups;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import org.openjfx.gamecore.*;

public class FireballPowerUp extends PowerUp {
    private double xPos;
    private double yPos;
    private Game game;
    private GameMulti gamemulti;
    private final double size = 20; // Taille du power-up

    public FireballPowerUp(double xPos, double yPos, Game game) {
        super(xPos, yPos);
        this.xPos = xPos;
        this.yPos = yPos;
        this.game = game;
    }
    public FireballPowerUp(double xPos, double yPos, GameMulti gamemulti) {
        super(xPos, yPos);
        this.xPos = xPos;
        this.yPos = yPos;
        this.gamemulti = gamemulti;
    }

    @Override
    public void fall() {
        yPos += 2; // Vitesse de chute
    }

    @Override
    public void render(GraphicsContext gc) {
        gc.setFill(Color.ORANGE); // Couleur du power-up
        gc.fillOval(xPos, yPos, size, size);
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(Color.RED); // Choisissez une couleur pour la fireball
        gc.fillOval(getxPos(), getyPos(), 20, 20); // Dessinez un cercle comme la fireball
    }

    @Override
    public void applyEffect(Racket racket) {
    }

    @Override
    public void applyEffect(Ball ball) {
    }

    @Override
    public boolean ToucherRaquette(Racket racket) {
        return xPos + size >= racket.getxPos() - racket.getWidth() / 2 &&
                xPos <= racket.getxPos() + racket.getWidth() / 2 &&
                yPos + size >= racket.getyPos() - racket.getHeight() / 2 &&
                yPos <= racket.getyPos() + racket.getHeight() / 2;
    }

    @Override
    public void deactivate() {
        // Implémentation de la désactivation si nécessaire
    }

    public double getxPos() {
        return xPos;
    }

    public double getyPos() {
        return yPos;
    }

    public double getSize() {
        return size;
    }
}
