package org.openjfx.menus;


import javafx.animation.ScaleTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.IOException;

import org.openjfx.*;
import org.openjfx.level.*;
import org.openjfx.utils.InvalidFormatException;
import org.openjfx.gamecore.*;

public class Selecteur {

    private Stage fenetre;
    private BreakOut gameApp;
    private int res;
    private static Selecteur instance;

    private Selecteur(Stage fenetre, BreakOut gameApp) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
    }

    public void showSelecteur() {
       
        VBox mainLayout = new VBox(30); 
        mainLayout.setAlignment(Pos.CENTER); 
        try{
            mainLayout.setStyle("-fx-background-image: url('org/openjfx/image/pause.jpg');" + "-fx-background-size: stretch;"+ "-fx-background-repeat: no-repeat;" + "-fx-background-position: center;");
        }catch (Exception e) {
            System.err.println("Erreur lors du chargement de l'image de fond: " + e.getMessage());
        }
        
        Label title = new Label("Select level");
        title.getStyleClass().add("font-titre");
        title.setAlignment(Pos.CENTER); 
        mainLayout.getChildren().add(title); 
    
        // Hbox c'est horizontal box pour disposer horizontalement les bouton
        HBox row1 = new HBox(20);
        HBox row2 = new HBox(20); 
        HBox row3 = new HBox(20);
    
        row1.setAlignment(Pos.CENTER);
        row2.setAlignment(Pos.CENTER);
        row3.setAlignment(Pos.CENTER);
    
        
        LevelButton(row1, "Level 1", "src/main/resources/org/openjfx/customLevel/level1.txt",1);
        LevelButton(row1, "Level 2", "src/main/resources/org/openjfx/customLevel/level2.txt",2);
        LevelButton(row1, "Level 3", "src/main/resources/org/openjfx/customLevel/level3.txt",3);
    
        LevelButton(row2, "Level 4", "src/main/resources/org/openjfx/customLevel/level4.txt",4);
        LevelButton(row2, "Level 5", "src/main/resources/org/openjfx/customLevel/level5.txt",5);
        LevelButton(row2, "Level 6", "src/main/resources/org/openjfx/customLevel/level6.txt",6);
    
        LevelButton(row3, "Level 7", "src/main/resources/org/openjfx/customLevel/level7.txt",7);
        LevelButton(row3, "Level 8", "src/main/resources/org/openjfx/customLevel/level8.txt",8);
        LevelButton(row3, "Level 9", "src/main/resources/org/openjfx/customLevel/level9.txt",9);
    
        mainLayout.getChildren().addAll(row1, row2, row3);
    
        Button playCustomLevelButton = StyleBoutton("Custom Level");
        playCustomLevelButton.getStyleClass().add("font-titre");
        playCustomLevelButton.setOnAction(event -> selectLevelAndStartGame());

        Button menuButton = StyleBoutton("Menu");
        menuButton.setOnAction(e -> retourMenu());
        menuButton.getStyleClass().add("font-titre");

        Button helpButton = StyleBoutton("Help");
        helpButton.getStyleClass().add("font-titre");

        Label helpText = new Label("Vous pouvez customiser la mise en page des briques dans Custom Level!\n" +
                "Pour cela il faut sélectionner un fichier texte valide.\n" +
                "\n" +
                "Instructions pour la création d'un fichier .txt valide:\n" +
                " - votre fichier doit contenir des caractères valides;\n" +
                " - votre fichier doit contenir au plus 14 lignes et 12 colonnes;\n" +
                " - les lignes doivent être de longueur uniforme.\n" +
                "\n" +
                "Les caractères valides:\n" +
                " '0' : brique générique        '3' : brique incassable\n" +
                " '1' : brique bonus aléatoire  '4' : brique explosive\n" +
                " '2' : brique dure             '_' : absence de brique");


        helpText.getStyleClass().add("font-titre2");
        helpText.setStyle("-fx-background-color: #2a1b59; -fx-text-fill: white; -fx-padding: 5;");
        helpText.setVisible(false); //le visibilité du texte pour qu'on voit pas au début
    

        helpButton.setOnMouseEntered(e -> {
            helpText.setVisible(true); // Affiche le texte quand le souris passe dussus
        });
        helpButton.setOnMouseExited(e -> {
            helpText.setVisible(false); // Masque le texte quand la souris s'en va
        });
    
        HBox buttonBox = new HBox(20);
        buttonBox.setAlignment(Pos.CENTER); 
        buttonBox.getChildren().addAll(playCustomLevelButton, helpButton); 

        HBox ReturnBox= new HBox(0);
        ReturnBox.setAlignment(Pos.BOTTOM_CENTER);
        ReturnBox.getChildren().addAll(menuButton);

        mainLayout.getChildren().addAll(buttonBox, helpText,ReturnBox); 
    

        Scene scene = new Scene(mainLayout, Window.width, Window.height);
        scene.getStylesheets().add("org/openjfx/styles.css");
        fenetre.setScene(scene);
        fenetre.setTitle("Breakout");
        fenetre.show();
    }
    
    private void selectLevelAndStartGame() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Text file", "*.txt")
        );
        File selectedFile = fileChooser.showOpenDialog(fenetre);
        try {
            LevelFromFile newLevel = new LevelFromFile(selectedFile,false);
            gameApp.startGame(new Game(newLevel, getLvlnumber(), gameApp.getSavePath()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InvalidFormatException e){
            System.err.println("Validation failed :"+ e.getMessage());
        }
    }

    private void LevelButton(HBox row, String buttonText, String fileName,int lvlnumber) {
        Button levelButton = StyleBoutton(buttonText);
        levelButton.getStyleClass().add("font-titre");
        levelButton.setOnAction(e -> {
            try {
                this.res = lvlnumber;
                File fileChooser = new File(fileName);
                if (!fileChooser.exists()) {
                    throw new IOException("Fichier non trouvé : " + fileName);
                }
                LevelFromFile level = new LevelFromFile(fileChooser,false);
                gameApp.startGame(new Game(level, lvlnumber, gameApp.getSavePath()));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            } catch (InvalidFormatException ex) {
                System.err.println("Validation failed :"+ ex.getMessage());
            }
        });
        SaveManager.Save save = gameApp.getCurrentSave();
        if(lvlnumber > save.highestEndedLevel+1) {
            levelButton.setDisable(true);
        }
        row.getChildren().add(levelButton);
    }
    


    private Button StyleBoutton(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-font-size: 24px; " +
                         "-fx-text-fill: white; " +
                         "-fx-background-color: rgba(0, 0, 0, 0.7); " +
                         "-fx-padding: 10; " +
                         "-fx-border-radius: 10; " +
                         "-fx-background-radius: 10; " +
                         "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0, 0, 0);");

        // Quand la souris entre sur le bouton
        button.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), button);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();

            button.setStyle("-fx-font-size: 24px; " +"-fx-text-fill: white; " +"-fx-background-color: rgba(183, 4, 4, 0.8); " + "-fx-padding: 10; " +"-fx-border-radius: 10; " +"-fx-background-radius: 10; " +"-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.8), 15, 0, 0, 0);");
        });

        button.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), button);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();

            button.setStyle("-fx-font-size: 24px; " +
                             "-fx-text-fill: white; " +
                             "-fx-background-color: rgba(0, 0, 0, 0.7); " +
                             "-fx-padding: 10; " +
                             "-fx-border-radius: 10; " +
                             "-fx-background-radius: 10; " +
                             "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0, 0, 0);");
        });

        return button;
    }

    public static Selecteur getInstance(Stage fenetre, BreakOut gameApp) {
        if (instance == null) {
            instance = new Selecteur(fenetre, gameApp);
        }
        return instance;
    }

    public int getLvlnumber() {
        return this.res;
    }

    public void setLvlnumber(int res) {
        this.res = res;
    }

    private void retourMenu(){
        gameApp.showMenu();
    }
}
