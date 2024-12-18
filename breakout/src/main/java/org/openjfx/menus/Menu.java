package org.openjfx.menus;

import javafx.animation.ScaleTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.text.NumberFormat.Style;

import javax.swing.JFileChooser;

import org.openjfx.*;


public class Menu {

    private Stage fenetre;
    private BreakOut gameApp; 
    private Audio audioManager;

    public Menu(Stage fenetre, BreakOut gameApp, Audio audioManager) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        this.audioManager = audioManager;
        Audio.getInstance().playMusic("/musique/fond1.mp3"); // à changer
        showMenu();
    }

    public void showMenu() {
        
        VBox mainLayout = new VBox(20);        
        mainLayout.setStyle("-fx-background-image: url('org/openjfx/image/throne.jpg');" +"-fx-background-size: stretch;" +"-fx-background-repeat: no-repeat;" +"-fx-background-position: center;");
                
        // Titre
        Label title = new Label("BREAKOUT");
        title.getStyleClass().add("font-titre");


        VBox buttonLayout = new VBox(20);
        buttonLayout.setAlignment(Pos.CENTER); // Centrer le contenu 

        Button continueSave = StyleBoutton("Jouer une partie");
        continueSave.getStyleClass().add("font-titre");
        continueSave.setOnAction(e -> loadSaveFromFile());

        Button playButton = StyleBoutton("Jouer");
        playButton.getStyleClass().add("font-titre");
        playButton.setOnAction(e -> LevelSelector()); 
        

        Button settingsButton =  StyleBoutton("Paramètres");
        settingsButton.getStyleClass().add("font-titre");
        settingsButton.setOnAction(e -> showSettings());
        
        Button multiButton = StyleBoutton("Multijoueur");
        multiButton.getStyleClass().add("font-titre");
        multiButton.setOnAction(e -> LevelSelectorMulti());

        Button exitButton = StyleBoutton("Quitter");
        exitButton.getStyleClass().add("font-titre");
        exitButton.setOnAction(e -> fenetre.close());

        buttonLayout.getChildren().addAll(continueSave ,playButton,settingsButton,multiButton, exitButton);

        mainLayout.getChildren().addAll(title, buttonLayout);

        mainLayout.setAlignment(Pos.CENTER); // Centrer tout le contenu

        Scene menuScene = new Scene(mainLayout, Window.width, Window.height); // c le window
        menuScene.getStylesheets().add("org/openjfx/styles.css");
        fenetre.setScene(menuScene);
        fenetre.setTitle(" BreakOut");
        fenetre.show();
    }


    public static Button StyleBoutton(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-font-size: 24px; " +"-fx-text-fill: white; " +"-fx-background-color: rgba(0, 0, 0, 0.7); " +"-fx-padding: 10; " + "-fx-border-radius: 10; " +"-fx-background-radius: 10; " +"-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0, 0, 0);"); 

        // quand on passe la souris sur le bouton
        button.setOnMouseEntered(e -> {
            ScaleTransition a = new ScaleTransition(Duration.millis(150), button);
            a.setToX(1.05);
            a.setToY(1.05);
            a.play();
            
            button.setStyle("-fx-font-size: 24px; " +"-fx-text-fill: white; " +"-fx-background-color: rgba(183, 4, 4, 0.8); " + "-fx-padding: 10; " +"-fx-border-radius: 10; " +"-fx-background-radius: 10; " +"-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.8), 15, 0, 0, 0);");
        });

        button.setOnMouseExited(e -> {
            ScaleTransition a = new ScaleTransition(Duration.millis(150), button);
            a.setToX(1.0);
            a.setToY(1.0);
            a.play();
            
            button.setStyle("-fx-font-size: 24px; " +"-fx-text-fill: white; " +"-fx-background-color: rgba(0, 0, 0, 0.7); " +"-fx-padding: 10; " + "-fx-border-radius: 10; " +"-fx-background-radius: 10; " +"-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0, 0, 0);");
        });

        return button;
    }

    private void LevelSelector() {
        Selecteur selecteur = Selecteur.getInstance(fenetre, gameApp);
        selecteur.showSelecteur();  
    }

    private void LevelSelectorMulti(){
        SelecteurMulti selecteur = new SelecteurMulti(fenetre, gameApp);
        selecteur.showSelecteur();
    }


    private void showSettings() {
        Settings settings = new Settings(fenetre, gameApp,audioManager);
        settings.showSettings();
    }

    private void loadSaveFromFile() {
        JFileChooser fileChooser = new JFileChooser();
        
        int result = fileChooser.showOpenDialog(null);   

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            gameApp.setSavePath(selectedFile.getAbsolutePath());
            gameApp.updateSave();
            // si la save est valide 
            try {
                LevelSelector();
            } catch(Exception e) {
                showError("erreur","Impossible de charger la sauvegarde" );
            }
        } else {
            showError("erreur","Impossible de charger la sauvegarde" );
        }
    }

    public void createNewSave() {
        
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title); 
        alert.setHeaderText(null); 
        alert.setContentText(message); 
        alert.showAndWait();
    }

}