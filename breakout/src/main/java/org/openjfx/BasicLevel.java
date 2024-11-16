package org.openjfx;


import static org.openjfx.Brick.brickHeight;
import static org.openjfx.Brick.brickWidth;

public class BasicLevel implements Level {
    //c'est le niveaux par defaut, pourra devenir notre niveau #1
    private int brickCols;
    private int brickRows;

    public BasicLevel(int brickCols, int brickRows) {
        this.brickCols = brickCols;
        this.brickRows = brickRows;
    }

    @Override
    public Brick[][] getBricks() {
        Brick[][] bricks= new Brick[brickRows][brickCols];
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                double brickX = j * (brickWidth + 5);
                double brickY = i * (brickHeight + 5);
                if (i == 4 && j == 7) {
                    bricks[i][j] = new WidthBuffBrick(brickX, brickY); // àa c'est un test voir
                    // si ça marche faudra
                    // faire un random pour
                    // la création
                } else {
                    bricks[i][j] = new Brick(brickX, brickY); // Briques normales
                }
            }
        }
        return bricks;
    }
}
