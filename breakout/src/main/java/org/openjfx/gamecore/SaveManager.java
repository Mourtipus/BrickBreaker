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

    private Game game;
    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    
    /**
     * @param game partie de jeu à sauvegarder
     */
    public SaveManager(Game game) {
        this.game = game;
    }

    public static void createNewProgressionSave(String folderPath, String filename) {
        
        ArrayList<Save> saves = new ArrayList<>();
        saves.add(new Save(1));
        createNewJsonFile(folderPath + "\\" + filename + ".json", saves);
    }

    public void saveProgression(String path) {
        
        ArrayList<Save> saves = new ArrayList<>();
        saves.add(new Save(game.getLevelNumber()));
        createNewJsonFile(path, saves);

    }

    public static Save loadProgression(String path){

        try (FileReader reader = new FileReader(path)) {
                                            
            Type listType = TypeToken.getParameterized(ArrayList.class, Save.class).getType();
            ArrayList<Save> dataInFile = new Gson().fromJson(reader, listType);
            return dataInFile.get(0);
        
        } catch (IOException e) {
            throw new RuntimeException("Fichier ilisible", e);
        }

    }

    public void saveScore() {
        
        LocalDateTime now = LocalDateTime.now();

        ArrayList<ScoreStructure> scores = new ArrayList<>();
        scores.add(new ScoreStructure(now.format(dateTimeFormatter), game.getScore()));

        saveDataInJsonFile("scores.json", scores, ScoreStructure.class);
    }

    /** Sauvegarde des données d'une arraylist quelconque en un fichier json 
     * 
     * @param <T> Type des données à mettre dans le fichier de sauvegarde json
     * @param path Chemin et nom du fichier de sauvegarde
     * @param dataToSave Liste structurée de toutes les données à mettre dans le fichier
     * @param typeClass Type de données 
     */
    private static <T> void saveDataInJsonFile(String path, ArrayList<T> dataToSave, Class<T> typeClass) {

        try {
            File saveFile = new File(path);

            // Verifie si le fichier n'existe pas et le créé
            if(saveFile.createNewFile()) {
                createNewJsonFile(path, dataToSave);
            } 
            // Sinon le lis et ecrit dessus
            else {
                writeToExistingJsonFile(path, dataToSave, typeClass);
            }

        } catch (IOException e) {
        }
    }

    private static <T> void createNewJsonFile(String path, ArrayList<T> dataToCreate) {
   
        Gson gson = new Gson();
    
        try {
            FileWriter fileWritter = new FileWriter(path);
            gson.toJson(dataToCreate, fileWritter);
            fileWritter.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static <T> void writeToExistingJsonFile(String path, ArrayList<T> dataToAdd, Class<T> typeClass) {

        Gson gson = new Gson();
        // lis le fichier 
        try (FileReader reader = new FileReader(path)) {
                                            
            Type listType = TypeToken.getParameterized(ArrayList.class, typeClass).getType();
            ArrayList<T> dataInFile = gson.fromJson(reader, listType);
            
            if(dataInFile != null) {
                for(T data : dataToAdd) {
                    dataInFile.add(data);
                }
            }

            // le remplace par un nouveau fichier avec les nouvelles données
            createNewJsonFile(path, dataInFile);
        
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**Classe qui est la structure d'un score dans le fichier json, necessaire pour enregistrer les scores avec gson*/
    private class ScoreStructure {
        private String date;
        private int score;
    
        ScoreStructure(String date, int score) {
            this.date = date;
            this.score = score;
        }
    }

    public static class Save {
        public int highestEndedLevel;

        Save(int currentLevel) {
            this.highestEndedLevel = currentLevel;
        }
    }
}