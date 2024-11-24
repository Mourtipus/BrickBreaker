package org.openjfx;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Settings {

    private Stage fenetre;
    private BreakOut gameApp;
    private double musicVolume = 0.5;  // Volume par défaut de la musique (50%)
    private double soundEffectsVolume = 0.5;  // Volume par défaut des effets sonores (50%)

    public Settings(Stage fenetre, BreakOut gameApp) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
    }

    public void showSettings() {
        VBox settingsLayout = new VBox(20);        
        settingsLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #ffcc00, #ff6600); -fx-padding: 20; -fx-alignment: center;");

        // Titre des paramètres
        Label title = new Label("PARAMÈTRES");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Arial", 60));

        // Slider pour le volume de la musique
        Label musicLabel = new Label("Volume de la musique");
        musicLabel.setTextFill(Color.WHITE);
        musicLabel.setFont(Font.font(20));

        Slider musicSlider = new Slider(0, 1, musicVolume); // Min = 0, Max = 1, Valeur par défaut = 0.5
        musicSlider.setShowTickMarks(true);
        musicSlider.setShowTickLabels(true);
        musicSlider.setMajorTickUnit(0.1);
        musicSlider.setBlockIncrement(0.1);

        musicSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            musicVolume = newValue.doubleValue();
            // Ici, vous pouvez connecter votre gestionnaire audio pour ajuster le volume de la musique
            System.out.println("Nouveau volume de la musique : " + musicVolume);
        });

        // Slider pour le volume des effets sonores
        Label soundEffectsLabel = new Label("Volume des effets sonores");
        soundEffectsLabel.setTextFill(Color.WHITE);
        soundEffectsLabel.setFont(Font.font(20));

        Slider soundEffectsSlider = new Slider(0, 1, soundEffectsVolume); // Min = 0, Max = 1, Valeur par défaut = 0.5
        soundEffectsSlider.setShowTickMarks(true);
        soundEffectsSlider.setShowTickLabels(true);
        soundEffectsSlider.setMajorTickUnit(0.1);
        soundEffectsSlider.setBlockIncrement(0.1);

        soundEffectsSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            soundEffectsVolume = newValue.doubleValue();
            // Ici, vous pouvez connecter votre gestionnaire audio pour ajuster le volume des effets sonores
            System.out.println("Nouveau volume des effets sonores : " + soundEffectsVolume);
        });

        // Bouton pour revenir au menu principal
        Button backButton = Menu.StyleBoutton("Retour");
        backButton.setOnAction(e -> {
            Menu menu = new Menu(fenetre, gameApp);
            menu.showMenu();
        });

        // Ajouter les éléments au layout
        settingsLayout.getChildren().addAll(title, musicLabel, musicSlider, soundEffectsLabel, soundEffectsSlider, backButton);
        settingsLayout.setAlignment(Pos.CENTER);

        // Afficher la scène des paramètres
        Scene settingsScene = new Scene(settingsLayout, Window.width, Window.height);
        fenetre.setScene(settingsScene);
    }
}
