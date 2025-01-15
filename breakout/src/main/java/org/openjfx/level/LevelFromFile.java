package org.openjfx.level;

import org.openjfx.utils.TriFunction;
import org.openjfx.bricks.Brick;
import org.openjfx.bricks.HardBrick;
import org.openjfx.bricks.UnbreakableBrick;
import org.openjfx.bricks.WidthBuffBrick;
import org.openjfx.utils.InvalidFormatException;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import org.openjfx.*;
import org.openjfx.bricks.*;
import java.util.Map;



public class LevelFromFile implements Level{

    String level  ="";
    List<String> lines;
    private boolean multi;

    //constructeur principal de niveaux a partir de fichiers textes
    public LevelFromFile(File f,boolean multi) throws IOException, InvalidFormatException {
        level = new String(Files.readAllBytes(Path.of(f.getAbsolutePath()))); //lecture du fichier .txt et le transformer en chaine de caracteres
        lines = turnToLines(level);
        validateFormat(lines);
        this.multi=multi;

    }

    //constructeur permettant de creer un Level a partir d'un String uniquement
    //il est untilisé uniquement dans les tests.
    public LevelFromFile(String s) throws InvalidFormatException{
        try{
            lines = turnToLines(s);
            validateFormat(lines);}
        catch(NullPointerException e){
            throw new InvalidFormatException("Le fichier est vide ou null");
        }
    }

    //methode permettant de transformer le String lu dans un fichier texte en une liste de String chacune representant une ligne de briques
    private static List<String> turnToLines(String level){
        List<String> lines= new java.util.ArrayList<>(level.lines().toList()); //decomposer la chaine en plusieurs lignes, pour les lire une par une dans validateFormat() et getBricks()
        lines.removeIf(s -> s.trim().isEmpty()); //debarasse des retours a la lignes et les lignes vides
        return lines;
    }

    public static void validateFormat(List<String> lines) throws InvalidFormatException{
        if( lines==null || lines.isEmpty()){
            throw new InvalidFormatException("Le fichier est vide ou null");
        }
        if(lines.size()>14){
            throw new InvalidFormatException("Il est interdit de construire plus de 14 lignes");
        }
        for (int i=0; i< lines.size(); i++){
            if (lines.get(i).length()>12){
                throw new InvalidFormatException("Il est interdit de construire plus de 12 colonnes");
            }
            if (lines.get(i).length()!=lines.get(0).length()){
                throw new InvalidFormatException("Il faut que toutes les lignes soient de la même longueur");
            }
            if (!lines.get(i).matches("[0-4_]+")){
                throw new InvalidFormatException("Le fichier contient des caractères que nous ne reconnaissons pas");
            }
        }


    }



    @Override
    public Brick[][] getBricks() {

        Map<Character, TriFunction<Double, Double,Boolean, Brick>> classMap = new HashMap<>(); //cette map permet d'associer un different constructeur selon le char lu dans le string
        //Les constructeurs de briques appellé sont ceux avec 3 paramètre (avec le boolean multi) 
        classMap.put('0', Brick::new);  //si on li le char '0', on sait qu'il faut instancier un objet de type Brick (une brique normale)
        classMap.put('1', WidthBuffBrick::new); //si on li le char '1', on sait qu'il faut instancier un objet de type WidthBuffBrick (une brique munie d'un power up)
        classMap.put('2', HardBrick::new);
        classMap.put('3', UnbreakableBrick::new);
        classMap.put('4', ExplosiveBrick::new);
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
                    TriFunction<Double, Double,Boolean ,Brick> constructor = classMap.get(digit); //chercher le constructeur correspondant a notre char actuel
                    if (constructor != null){ //existance de ce contructeur
                        double brickX = j * (Brick.brickWidth + 5); //mettre a jour la position
                        double brickY = i * (Brick.brickHeight + 5);
                        bricks[i][j]=constructor.apply(brickX, brickY,multi); //appeler le constructeur correspondant avec ses arguments

                    }
                }

            }

        }
    
        return bricks;
    }



}
