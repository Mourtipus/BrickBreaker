package org.openjfx;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Menu {

    private Stage fenetre;
    private BreakOut gameApp; 

    public Menu(Stage fenetre, BreakOut gameApp) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        showMenu();
    }

    private void showMenu() {
        
        VBox mainLayout = new VBox(20);        
        mainLayout.setStyle(" -fx-background-color:black; -fx-padding: 20; -fx-alignment: center;");
                
        // Titre
        Label title = new Label("BRICKS");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font(30));

        VBox buttonLayout = new VBox(10);
        buttonLayout.setAlignment(Pos.CENTER); // Centrer le contenu 

        Button playButton = new Button("Jouer");
        playButton.setOnAction(e -> gameApp.startGame());
        playButton.setStyle("-fx-font-size: 24px; -fx-text-fill: black;");

        Button settingsButton = new Button("Paramètres");
        settingsButton.setOnAction(e -> showSettings());
        settingsButton.setStyle("-fx-font-size: 24px; -fx-text-fill: black;");

        buttonLayout.getChildren().addAll(playButton, settingsButton);

        mainLayout.getChildren().addAll(title, buttonLayout);

        mainLayout.setAlignment(Pos.CENTER); // Centrer tout le contenu

        Scene menuScene = new Scene(mainLayout, Window.width, Window.height); // c le window
        fenetre.setScene(menuScene);
        fenetre.setTitle(" BreakOut");
        fenetre.show();
    }

    private void showSettings() {
        //settings a faire
    }
}