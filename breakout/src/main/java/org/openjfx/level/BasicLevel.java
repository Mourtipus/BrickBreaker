package org.openjfx.level;

import java.util.Random;

import org.openjfx.bricks.*;

public class BasicLevel implements Level {
    // c'est le niveaux par defaut, pourra devenir notre niveau #1
    private int brickCols;
    private int brickRows;
    private boolean multi;
    private final double powerUpProba = 0.1; // géréer la probabilité d'avoir une brique buff, à modifier
    private final double HardBrick = 0.05;
    private final double BriqueExplosif = 0.05;
    private Random random = new Random();

    public BasicLevel(int brickCols, int brickRows, boolean multi) {
        this.brickCols = brickCols;
        this.brickRows = brickRows;
        this.multi = multi;
    }

    @Override
    public Brick[][] getBricks() {
        Brick[][] bricks= new Brick[brickRows][brickCols];
        if(!multi){
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    double brickX = j * (Brick.brickWidth + 5);
                    double brickY = i * (Brick.brickHeight + 5);
                    if (random.nextDouble()<powerUpProba) {  
                        bricks[i][j] = new WidthBuffBrick(brickX, brickY); // àa c'est un test voir                                                                      
                    } 
                    else if(random.nextDouble()<HardBrick){
                        bricks[i][j] = new HardBrick(brickX, brickY);
       
                    }else if (random.nextDouble() < BriqueExplosif) {
                        bricks[i][j] = new ExplosiveBrick(brickX, brickY); // Brique explosive
    
                    }
                    else {
                        bricks[i][j] = new Brick(brickX, brickY); // Briques normales
                    }
                
                }
            }
        }else{
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    double brickX = j * (Brick.brickWidth + 5);
                    double brickY = i * (Brick.brickHeight + 5);
                    if (random.nextDouble()<powerUpProba) {  
                        bricks[i][j] = new WidthBuffBrick(brickX, brickY,multi); // àa c'est un test voir                                                                      
                    } 
                    else if(random.nextDouble()<HardBrick){
                        bricks[i][j] = new HardBrick(brickX, brickY,multi);
       
                    }else if (random.nextDouble() < BriqueExplosif) {
                        bricks[i][j] = new ExplosiveBrick(brickX, brickY); // Brique explosive
    
                    }
                    else {
                        bricks[i][j] = new Brick(brickX, brickY,multi); // Briques normales
                    }
                
                }
            }
        }
        
        return bricks;
    }
}
