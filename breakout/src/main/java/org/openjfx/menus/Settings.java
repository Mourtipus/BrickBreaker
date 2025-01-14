package org.openjfx.menus;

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
import org.openjfx.soundmanagement.*;
import org.openjfx.*;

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
        try{
            settingsLayout.setStyle("-fx-background-image: url('org/openjfx/image/biblio.jpg');" + "-fx-background-size: stretch;"+ "-fx-background-repeat: no-repeat;" + "-fx-background-position: center;");
        }catch (Exception e) {
            System.err.println("Erreur lors du chargement de l'image de fond: " + e.getMessage());
        }
    

        // Titre des paramètres
        Label title = new Label("PARAMÈTRES");
        title.getStyleClass().add("font-titre");
        settingsLayout.getChildren().add(title);

        // Ajouter les paramètres de son
        SonMusique sonMusique = new SonMusique(audio);

        settingsLayout.getChildren().addAll(sonMusique.getControls());

        // Bouton pour revenir au menu principal
        Button backButton = Menu.StyleBoutton("Retour");
        backButton.getStyleClass().add("font-titre");
        backButton.setOnAction(e -> {
            Menu menu = new Menu(fenetre, gameApp, audio);
            menu.showMenu();
        });

        settingsLayout.getChildren().add(backButton);
        settingsLayout.setAlignment(Pos.CENTER);

        // Afficher la scène des paramètres
        Scene settingsScene = new Scene(settingsLayout, Window.width, Window.height);
        settingsScene.getStylesheets().add("org/openjfx/styles.css");
        fenetre.setScene(settingsScene);
    }
}
