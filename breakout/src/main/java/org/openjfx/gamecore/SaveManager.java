package org.openjfx.gamecore;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;

import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

import java.util.ArrayList;

/**
 *  Cette classe permet de sauvegarder et charger des parties
 */
public class SaveManager {

    // classe qui est la structure d'un score, necessaire pour enregistrer les scores avec gson
    class ScoreStructure {
        private String date;
        private int score;

        ScoreStructure(String date, int score) {
            this.date = date;
            this.score = score;
        }
    }

    private Game game;
    Gson gson = new Gson();
    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    String saveFilePath = "scores.json";
    
    /**
     * @param game partie de jeu à sauvegarder
     */
    public SaveManager(Game game) {
        this.game = game;
    }

    public void saveProgression() {
        
    }

    public void loadProgression() {

    }

    public void saveScore() {
        
        LocalDateTime now = LocalDateTime.now();

        try {
            File saveFile = new File("scores.json");

            // verifie si le fichier n'existe pas et le créé
            if(saveFile.createNewFile()) {

                ArrayList<ScoreStructure> scores = new ArrayList<>();
                scores.add(new ScoreStructure(now.format(dateTimeFormatter), game.getScore()));
                
                addScoresToSaveFile(scores);
            } 
            // sinon le lis et ecrit dessus
            else {

                // lecture du fichier
                try (FileReader reader = new FileReader("scores.json")) {
                                        
                    Type listType = new TypeToken<ArrayList<ScoreStructure>>(){}.getType();
                    ArrayList<ScoreStructure> scores = gson.fromJson(reader, listType);

                    if(scores != null) {
                        scores.add(new ScoreStructure(now.format(dateTimeFormatter), game.getScore()));
                    }
                    
                    addScoresToSaveFile(scores);
                    
                } catch (IOException e) {
                    System.out.println("Impossible de lire le fichier");
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void addScoresToSaveFile(ArrayList<ScoreStructure> scores) {

        try {

            FileWriter fileWritter = new FileWriter(this.saveFilePath);
            gson.toJson(scores, fileWritter);
            fileWritter.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
