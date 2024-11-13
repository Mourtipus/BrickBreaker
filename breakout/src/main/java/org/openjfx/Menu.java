package org.openjfx;

import javafx.animation.ScaleTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.IOException;

public class Menu {

    private Stage fenetre;
    private BreakOut gameApp; 

    public Menu(Stage fenetre, BreakOut gameApp) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        showMenu();
    }

    public void showMenu() {
        
        VBox mainLayout = new VBox(20);        
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #ffcc00, #ff6600); -fx-padding: 20; -fx-alignment: center;");
                
        // Titre
        Label title = new Label("BREAKOUT");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Arial", 60));

        VBox buttonLayout = new VBox(20);
        buttonLayout.setAlignment(Pos.CENTER); // Centrer le contenu 

        Button playButton = StyleBoutton("Jouer");
        playButton.setOnAction(e -> gameApp.startGame(new Game(new BasicLevel(12, 5))));
        

        Button settingsButton =  StyleBoutton("Paramètres");
        settingsButton.setOnAction(e -> showSettings());
        
        Button playCustomLevelbutton = StyleBoutton("Custom Level");
        playCustomLevelbutton.setOnAction(event -> {
            selectLevelAndStartGame();
        });

        Button exitButton = StyleBoutton("Quitter");
        exitButton.setOnAction(e -> fenetre.close());

        buttonLayout.getChildren().addAll(playButton, settingsButton,playCustomLevelbutton, exitButton);

        mainLayout.getChildren().addAll(title, buttonLayout);

        mainLayout.setAlignment(Pos.CENTER); // Centrer tout le contenu

        Scene menuScene = new Scene(mainLayout, Window.width, Window.height); // c le window
        fenetre.setScene(menuScene);
        fenetre.setTitle(" BreakOut");
        fenetre.show();
    }

    private void selectLevelAndStartGame() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Text file", "*.txt")
        );
        File selectedFile = fileChooser.showOpenDialog(fenetre);
        try {
            LevelFromFile newLevel = new LevelFromFile(selectedFile);
            gameApp.startGame(new Game(newLevel));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Button StyleBoutton(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-font-size: 24px; " +"-fx-text-fill: white; " +"-fx-background-color: rgba(0, 0, 0, 0.7); " +"-fx-padding: 10; " + "-fx-border-radius: 10; " +"-fx-background-radius: 10; " +"-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0, 0, 0);"); 

        // quand on passe la souris sur le bouton
        button.setOnMouseEntered(e -> {
            ScaleTransition a = new ScaleTransition(Duration.millis(150), button);
            a.setToX(1.05);
            a.setToY(1.05);
            a.play();
            
            button.setStyle("-fx-font-size: 24px; " +"-fx-text-fill: white; " +"-fx-background-color: rgba(255, 100, 0, 0.8); " + "-fx-padding: 10; " +"-fx-border-radius: 10; " +"-fx-background-radius: 10; " +"-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.8), 15, 0, 0, 0);");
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

    private void showSettings() {
        //settings a faire
    }
}