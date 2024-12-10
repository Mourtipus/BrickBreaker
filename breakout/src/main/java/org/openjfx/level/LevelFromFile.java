package org.openjfx.level;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.openjfx.bricks.*;

public class LevelFromFile implements Level {

    private String level = "";
    private boolean multi;

    public LevelFromFile(File f,boolean multi) throws IOException {
        // Lecture du fichier .txt et transformation en chaîne de caractères
        level = new String(Files.readAllBytes(Path.of(f.getAbsolutePath())));
        this.multi=multi;

    }

    @Override
    public Brick[][] getBricks() {
        // Divise la chaîne en lignes
        List<String> lines = level.lines().toList();

        int rows = lines.size(); // Nombre de lignes
        int cols = lines.get(0).length(); // Nombre de colonnes
        Brick[][] bricks = new Brick[rows][cols]; // Initialisation du tableau de briques
        if(!multi){
            for (int i = 0; i < rows; i++) { // Parcours des lignes
                for (int j = 0; j < cols; j++) { // Parcours des colonnes
                    char digit = lines.get(i).charAt(j); // Caractère actuel
                    double brickX = j * (Brick.brickWidth + 5);
                    double brickY = i * (Brick.brickHeight + 5);
    
                    // Détermine le type de brique en fonction du caractère
                    if (digit == '_') {
                        bricks[i][j] = null; // Pas de brique
                    } else if (digit == '0') {
                        bricks[i][j] = new Brick(brickX, brickY); // Brique normale
                    } else if (digit == '1') {
                        bricks[i][j] = new WidthBuffBrick(brickX, brickY); // Brique avec power-up
                    } else if (digit == '2') {
                        bricks[i][j] = new HardBrick(brickX, brickY); // Brique dure
                    }else if (digit == '3') {
                        bricks[i][j] = new UnbreakableBrick(brickX, brickY); // Brique incassable
                    }
                }
            }
        }else{
            for (int i = 0; i < rows; i++) { // Parcours des lignes
                for (int j = 0; j < cols; j++) { // Parcours des colonnes
                    char digit = lines.get(i).charAt(j); // Caractère actuel
                    double brickX = j * (Brick.brickWidth + 5);
                    double brickY = i * (Brick.brickHeight + 5);
    
                    // Détermine le type de brique en fonction du caractère
                    if (digit == '_') {
                        bricks[i][j] = null; // Pas de brique
                    } else if (digit == '0') {
                        bricks[i][j] = new Brick(brickX, brickY,multi); // Brique normale
                    } else if (digit == '1') {
                        bricks[i][j] = new WidthBuffBrick(brickX, brickY,multi); // Brique avec power-up
                    } else if (digit == '2') {
                        bricks[i][j] = new HardBrick(brickX, brickY,multi); // Brique dure
                    }else if (digit == '3') {
                        bricks[i][j] = new UnbreakableBrick(brickX, brickY,multi); // Brique incassable
                    }
                }
            }
        }

        

        return bricks;
    }
}
