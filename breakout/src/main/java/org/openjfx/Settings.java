package org.openjfx;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class Settings {

    private Stage fenetre;
    private BreakOut gameApp; 
    private Audio audio;
    


    public Settings(Stage fenetre, BreakOut gameApp, Audio audio) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        this.audio = audio;
        audio.setMusicVolume(audio.getMusicVolume());
        this.audio.playMusic("/musique/fond1.mp3");
    }

    public void showSettings() {
        VBox settingsLayout = new VBox(20);        
        settingsLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #ffcc00, #ff6600); -fx-padding: 20; -fx-alignment: center;");

        // Titre des paramètres
        Label title = new Label("PARAMÈTRES");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Arial", 60));
        settingsLayout.getChildren().add(title);

        // Ajouter les paramètres de son
        SonMusique sonMusique = new SonMusique(audio);
        SonEffets sonEffets = new SonEffets(audio);  //à faire

        settingsLayout.getChildren().addAll(sonMusique.getControls(), sonEffets.getControls());

        // Bouton pour revenir au menu principal
        Button backButton = Menu.StyleBoutton("Retour");
        backButton.setOnAction(e -> {
            Menu menu = new Menu(fenetre, gameApp, audio);
            menu.showMenu();
        });

        settingsLayout.getChildren().add(backButton);
        settingsLayout.setAlignment(Pos.CENTER);

        // Afficher la scène des paramètres
        Scene settingsScene = new Scene(settingsLayout, Window.width, Window.height);
        fenetre.setScene(settingsScene);
    }
}
