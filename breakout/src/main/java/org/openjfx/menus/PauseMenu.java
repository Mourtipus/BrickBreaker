package org.openjfx.menus;
import javafx.animation.ScaleTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

import org.openjfx.BreakOut;
import org.openjfx.Window;
import org.openjfx.gamecore.Game;
import org.openjfx.soundmanagement.Audio;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class PauseMenu {

    private Stage fenetre;
    private BreakOut gameApp;
    private Audio audioManager;
    private VBox menu;
    private Scene scene;

    public PauseMenu(Stage fenetre, BreakOut gameApp, Audio audioManager){
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        this.audioManager = audioManager;
        this.menu = buildPauseMenu();
        scene = fenetre.getScene();
    }

    //fonction qui creer le menu pause suivant un certain format
    public VBox buildPauseMenu(){

        Label title = new Label("Pause");
        title.setFont(new Font("Arial", 48)); // Taille de police 48
        title.setTextFill(Color.RED); 
        
        
        VBox pause_menu = new VBox(20);
        try{
            pause_menu.setStyle("-fx-background-image: url('org/openjfx/image/pause.jpg');" + "-fx-background-size: stretch;"+ "-fx-background-repeat: no-repeat;" + "-fx-background-position: center;");
        }catch (Exception e) {
            System.err.println("Erreur lors du chargement de l'image de fond: " + e.getMessage());
        }

        Button resumeButton = StyleBoutton("Resume");
        Button settingsButton = StyleBoutton("Settings");
        Button menuButton = StyleBoutton("Menu");
        Button quitButton = StyleBoutton("Quit");
        pause_menu.getChildren().addAll(title,resumeButton, settingsButton, menuButton, quitButton );

        pause_menu.setAlignment(Pos.CENTER);

        resumeButton.setOnAction(e -> {
            hidePauseMenu();
            resume();
        });
        settingsButton.setOnAction(e -> showSettings());
        menuButton.setOnAction(e -> retourMenu());
        quitButton.setOnAction(e -> fenetre.close());
        return pause_menu;
    }

    //fonction qui permet de reprendre la partie de jeu
    public void resume(){
        fenetre.setFullScreen(true);
        gameApp.setPaused(false);
        CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000); //pour donner une seconde de plus au joueur apres avoir cliquer sur 'resume'
                gameApp.getGameLoop().play();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return null;
        });
    }

    //fonction qui sert a afficher le menu pause
    public void showPauseMenu(){
        fenetre.setScene(new Scene(new StackPane(this.menu))); // la scene du menu
        this.menu.setVisible(true);
    }

    //fonction qui sert a cacher le menu pause
    public void hidePauseMenu(){
        fenetre.setScene(scene); //la scene de la partie de jeu
        this.menu.setVisible(false);
    }

    //fonction qui ramene au menu de depart
    private void retourMenu() {
        gameApp.showMenu();
    }

    //fonction qui affiche les reglages du jeu
    private void showSettings() {
        Settings settings = new Settings(fenetre, gameApp,audioManager);
        settings.showSettings();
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
}
