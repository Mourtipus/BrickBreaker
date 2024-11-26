package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class DoubleBallPowerup extends PowerUp {

    private Game game; // Référence à l'instance du jeu

    public DoubleBallPowerup(double xPos, double yPos, Game game) {
        super(xPos, yPos); // Appel du constructeur de PowerUp
        this.game = game; // Sauvegarder l'instance du jeu
    }

    @Override
    protected void draw(GraphicsContext gc) {
        // Dessiner le power-up (par exemple, un cercle ou une autre forme distinctive)
        gc.setFill(Color.YELLOW); // On choisit la couleur jaune pour représenter le power-up
        gc.fillOval(getxPos(), getyPos(), 20, 20); // Dessiner un cercle pour représenter le power-up
    }

    @Override
    public void applyEffect(Racket racket) {
        // Pour ce power-up, nous n'appliquons pas d'effet direct au racket
    }

    @Override
    public void applyEffect(Ball ball) {
        // appliquee l'effet à la balle : crée une nouvelle balle
        Ball newBall = new Ball(Window.width / 2, Window.height / 2);

        newBall.setxSpeed(5); // Copier la vitesse X
        newBall.setySpeed(5);

        newBall.setDirectionX(0);

        newBall.setDirectionY(-5);

        game.addBall(newBall);
    }

    @Override
    public void deactivate() {
        super.deactivate(); // Appeler la méthode de la classe parente pour désactiver ce power-up
    }
}
