package org.openjfx;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;

import static org.openjfx.Brick.brickHeight;
import static org.openjfx.Brick.brickWidth;

public class LevelFromFile implements Level{

    String level  ="";

    public LevelFromFile(File f) throws IOException {
        level = new String(Files.readAllBytes(Path.of(f.getAbsolutePath()))); //lecture du fichier .txt et le transormer en chaine de caracteres
    }

    @Override
    public Brick[][] getBricks() {
        // Split the input string into lines
       List<String> lines = level.lines().toList(); //decomposer la chaine en plusieurs lignes, pour les lire une par une dans la boucle

        Map<Character, BiFunction<Double, Double, Brick>> classMap = new HashMap<>(); //cette map permet d'associer un different constructeur selon le char lu dans le string
        classMap.put('0', Brick::new);  //si on li le char '0', on sait qu'il faut instancier un objet de type Brick (une brique normale)
        classMap.put('1', WidthBuffBrick::new); //si on li le char '1', on sait qu'il faut instancier un objet de type WidthBuffBrick (une brique munie d'un power up)
        // ce code est facilement modifiable avec la creation de nouveaux types de briques

        int rows = lines.size(); //nombre de lignes
        int cols = lines.get(0).length(); //nombre de colonnes
        Brick[][] bricks= new Brick[rows][cols]; //ce tableau precise la mise en page des briques, il permet la construction du Level

        for (int i = 0; i < rows; i++) { //parcour des char

            for (int j=0; j < cols; j++){
                char digit = lines.get(i).charAt(j); //notre char actuel

                if (digit == '_'){
                    bricks[i][j]= null; //ne construit pas de brique a cet emplacement
                }
                else {
                    BiFunction<Double, Double, Brick> constructor = classMap.get(digit); //chercher le constructeur correspondant a notre char actuel
                    if (constructor != null){ //existance de ce contructeur
                        double brickX = j * (brickWidth + 5); //mettre a jour la position
                        double brickY = i * (brickHeight + 5);
                        bricks[i][j]=constructor.apply(brickX, brickY); //appeler le constructeur correspondant avec ses arguments

                    }
                }

            }

        }
        return bricks;
    }



}
