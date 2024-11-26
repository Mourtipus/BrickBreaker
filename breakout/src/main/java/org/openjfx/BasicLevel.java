package org.openjfx;

import java.util.Random;

import static org.openjfx.Brick.brickHeight;
import static org.openjfx.Brick.brickWidth;

public class BasicLevel implements Level {
    // c'est le niveaux par defaut, pourra devenir notre niveau #1
    private int brickCols;
    private int brickRows;
    private final double powerUpProba = 0.1; // géréer la probabilité d'avoir une brique buff, à modifier
    private final double HardBrick = 0.05;
    private final double BriqueExplosif = 0.05;

    private Random random = new Random();

    public BasicLevel(int brickCols, int brickRows) {
        this.brickCols = brickCols;
        this.brickRows = brickRows;
    }

    @Override
    public Brick[][] getBricks() {
        Brick[][] bricks = new Brick[brickRows][brickCols];
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                int type = random.nextInt(2);
                double brickX = j * (brickWidth + 5);
                double brickY = i * (brickHeight + 5);
                if (random.nextDouble() < powerUpProba) {
                    bricks[i][j] = new WidthBuffBrick(brickX, brickY); // àa c'est un test voir
                } else if (random.nextDouble() < HardBrick) {
                    bricks[i][j] = new HardBrick(brickX, brickY);
                } else if (random.nextDouble() < BriqueExplosif) {
                    bricks[i][j] = new ExplosiveBrick(brickX, brickY, 1); // Brique explosive

                } else {
                    bricks[i][j] = new Brick(brickX, brickY); // Briques normales
                }

            }
        }
        return bricks;
    }
}
