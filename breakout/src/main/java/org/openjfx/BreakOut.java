package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.input.KeyEvent;


import org.openjfx.gamecore.*;
import org.openjfx.menus.*;

public class BreakOut extends Application {

    private Window window;
    private Game currentGame;
    private Stage fenetre;
    private Menu menu;
    private LvlEnd end;
    private Timeline gameLoop; 
    private boolean toucheGauche = false;
    private boolean toucheDroite = false;
    private final double vitesseRaquette = 7;

    private SaveManager.Save currentSave;

    @Override
    public void start(Stage stage) {
        this.fenetre = stage;
        window = new Window();

        
        try {
            currentSave = SaveManager.loadProgression();
        }
        catch(RuntimeException e) {

        }

        // Afficher le menu
        menu = new Menu(fenetre, this);
        
    }

    //code pour le choix du type de niveau
    public void startGame(Game currentGame) {

        if (gameLoop != null) {
            gameLoop.stop(); 
        }

        this.currentGame = currentGame;
        Canvas canvas = new Canvas(Window.width, Window.height);
        // Cette classe permet de dessiner des formes, des textes etc...
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Prise en charge des evenements de clics de la souris
		canvas.setOnMouseMoved(mouseEvent -> currentGame.handleMouseMovementInput(mouseEvent));
        //Prise en charge des evenement lier au clavier
        fenetre.addEventHandler(KeyEvent.KEY_PRESSED, this::toucheEnfoncer);
        fenetre.addEventHandler(KeyEvent.KEY_RELEASED, this::toucheRelacher);


        gameLoop = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        gameLoop.setCycleCount(Timeline.INDEFINITE);

        window.setupStage(fenetre, canvas);


        gameLoop.play();
    }

    public void showMenu() {

        if (gameLoop != null) {
            gameLoop.stop(); 
        }
        menu.showMenu();  
    }


    // Boucle de jeu qui s'execute plusieurs fois par secondes (à toutes les frames)
    private void run(GraphicsContext gc) {

        // remplit le fond d'écran en noir
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, Window.width, Window.height);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));

        // Si la partie n'est pas finie on continue de la mettre a jour
        if (!currentGame.isOver()) {
            if (toucheGauche) {
                currentGame.moveRacket(-vitesseRaquette);
            }
            if (toucheDroite) {
                currentGame.moveRacket(vitesseRaquette);
            }
            currentGame.run(gc);
        }
        // Sinon on affiche l'écran de fin de partie
        else {
            gameLoop.stop();
            end = new LvlEnd(fenetre, this,currentGame);
		}
	}

    private void toucheEnfoncer(KeyEvent event) {
        switch (event.getCode()) {
            case LEFT -> toucheGauche = true;  
            case RIGHT -> toucheDroite = true; 
            case Q -> toucheGauche = true;      
            case D -> toucheDroite = true;     
        }
    }

    private void toucheRelacher(KeyEvent event) {
        switch (event.getCode()) {
            case LEFT -> toucheGauche = false;  
            case RIGHT -> toucheDroite = false; 
            case Q -> toucheGauche = false;     
            case D -> toucheDroite = false;     
        }
    }


    public static void main(String[] args) {
        launch(args);
    }

    public SaveManager.Save getCurrentSave() {
        return currentSave;
    }
    public void setCurrentSave(SaveManager.Save currentSave) {
        this.currentSave = currentSave;
    }
}

