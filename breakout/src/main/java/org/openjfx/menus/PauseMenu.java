package org.openjfx.menus;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.openjfx.BreakOut;
import org.openjfx.Window;
import org.openjfx.gamecore.Game;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class PauseMenu {

    private Stage fenetre;
    private BreakOut gameApp;
    private VBox menu;
    private Scene scene;

    public PauseMenu(Stage fenetre, BreakOut gameApp){
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        this.menu = buildPauseMenu();
        scene = fenetre.getScene();
    }

    //fonction qui creer le menu pause suivant un certain format
    public VBox buildPauseMenu(){
        VBox pause_menu = new VBox(20);

        Button resumeButton = new Button("Resume");
        Button settingsButton = new Button("Settings");
        Button menuButton = new Button("Menu");
        Button quitButton = new Button("Quit");
        pause_menu.getChildren().addAll(resumeButton, settingsButton, menuButton, quitButton );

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
        //settings a faire
    }
}
