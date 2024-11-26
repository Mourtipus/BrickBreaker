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
        // Appliquer l'effet à la balle : créer une nouvelle balle
        Ball newBall = new Ball(ball.getxPos(), ball.getyPos());
        newBall.setxPos(ball.getxPos() + 10); // Décaler la nouvelle balle sur l'axe X
        newBall.setyPos(ball.getyPos() + 10); // Décaler la nouvelle balle sur l'axe Y
        newBall.setxSpeed(ball.getxSpeed()); // Copier la vitesse X
        newBall.setySpeed(ball.getySpeed()); // Copier la vitesse Y
        newBall.setDirectionX(ball.getDirectionX()); // Copier la direction X
        newBall.setDirectionY(ball.getDirectionY()); // Copier la direction Y

        game.addBall(newBall);
    }

    @Override
    public void deactivate() {
        super.deactivate(); // Appeler la méthode de la classe parente pour désactiver ce power-up
    }
}
