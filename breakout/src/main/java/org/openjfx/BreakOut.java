package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.openjfx.gamecore.Game;
import org.openjfx.gamecore.GameMulti;
import org.openjfx.menus.LvlEnd;
import org.openjfx.menus.Menu;
import org.openjfx.menus.PauseMenu;

import org.openjfx.gamecore.*;
import org.openjfx.soundmanagement.Audio;

import org.openjfx.menus.Selecteur;
public class BreakOut extends Application {

    private Window window;
    private Game currentGame;
    private Stage fenetre;
    private Menu menu;
    private Selecteur selecteur;
    private LvlEnd end;
    private PauseMenu pause_menu;
    private Timeline gameLoop;
    private boolean paused;
    private boolean toucheGauche = false;
    private boolean toucheDroite = false;
    private boolean toucheGauche1 = false;
    private boolean toucheDroite1 = false;
    private boolean toucheGauche2 = false;
    private boolean toucheDroite2 = false;
    private boolean spaceKeyFocused = false;
    private final double vitesseRaquette = 7;
    private GameMulti game1;
    private GameMulti game2;

    private SaveManager.Save currentSave;
    private String savePath = null;

    public Timeline getGameLoop(){
        return this.gameLoop;
    }

    public void setPaused(boolean b){
        this.paused=b;
    }

    @Override
    public void start(Stage stage) {
       
        this.fenetre = stage;
        window = new Window();
        
        this.selecteur = Selecteur.getInstance(fenetre, this);
        Audio.getInstance().playMusic("/musique/fond1.mp3");

        // premier chargement de la save
        updateSave();

        // Afficher le menu
        menu = new Menu(fenetre, this, Audio.getInstance());

        //Prise en charge des evenement lier au clavier
        fenetre.addEventHandler(KeyEvent.KEY_PRESSED, this::toucheEnfoncer);
        fenetre.addEventHandler(KeyEvent.KEY_RELEASED, this::toucheRelacher);

        
    }
    

    // code pour le choix du type de niveau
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
        canvas.setOnMouseClicked(mouseEvent -> currentGame.handleMouseClick(mouseEvent));

        gameLoop = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        gameLoop.setCycleCount(Timeline.INDEFINITE);

        window.setupStage(fenetre, canvas);


        gameLoop.play();
    }
    public void startGame(GameMulti game1,GameMulti game2){

        if (gameLoop != null) {
            gameLoop.stop(); 
        }

        this.game1 = game1;
        this.game2 = game2;
        Canvas canvas1 = new Canvas(Window.width/2, Window.height);
        Canvas canvas2 = new Canvas(Window.width/2, Window.height);
        // Cette classe permet de dessiner des formes, des textes etc...
        GraphicsContext gc1 = canvas1.getGraphicsContext2D();
        
        // Cette classe permet de dessiner des formes, des textes etc...
        GraphicsContext gc2 = canvas2.getGraphicsContext2D();

        gameLoop = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc1,gc2)));
        gameLoop.setCycleCount(Timeline.INDEFINITE);

        window.setupStage(fenetre, canvas1,canvas2);

        gameLoop.play();
    }

    private void run(GraphicsContext gc1,GraphicsContext gc2) {

        // remplit le fond d'écran en noir
        gc1.setFill(Color.BLACK);
        gc1.fillRect(0, 0, Window.width/2, Window.height);

        gc1.setFill(Color.WHITE);
        gc1.setFont(Font.font(25));

        gc2.setFill(Color.YELLOWGREEN);
        gc2.fillRect(0, 0, Window.width/2, Window.height);

        gc2.setFill(Color.BLACK);
        gc2.setFont(Font.font(25));

        // Si la partie n'est pas finie on continue de la mettre a jour
        if (!game1.isOver() || !game2.isOver()) {
            if (toucheGauche1) {
                game1.moveRacket(-vitesseRaquette);
            }
            if (toucheDroite1) {
                game1.moveRacket(vitesseRaquette);
            }
            if (toucheGauche2) {
                game2.moveRacket(-vitesseRaquette);
            }
            if (toucheDroite2) {
                game2.moveRacket(vitesseRaquette);
            }
            if(spaceKeyFocused) {
                game1.launchBall();
                game2.launchBall();
            }
            game1.run(gc1);
            game2.run(gc2);
        
        }
        // Sinon on affiche l'écran de fin de partie
        else {
            gameLoop.stop();
            end = new LvlEnd(fenetre, this,game1,game2);
		}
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
            if(spaceKeyFocused) {
                currentGame.launchBall();
            }
            currentGame.run(gc);
        }
        // Sinon on affiche l'écran de fin de partie
        else {
            gameLoop.stop();
            end = new LvlEnd(fenetre, this,currentGame,selecteur);
		}
	}

    private void toucheEnfoncer(KeyEvent event) {
        switch (event.getCode()) {
                    case LEFT -> {toucheGauche = true; toucheGauche2=true; }
                    case RIGHT -> {toucheDroite = true; toucheDroite2=true;}
                    case Q -> {toucheGauche = true; toucheGauche1=true; }      
                    case D -> {toucheDroite = true; toucheDroite1=true;}
                    case SPACE -> spaceKeyFocused = true;
            case ENTER -> {
                        if (paused){
                        pause_menu.hidePauseMenu();
                        pause_menu.resume();
                    } else{
                         gameLoop.pause();
                         pause_menu = new PauseMenu(fenetre, this, Audio.getInstance());
                         pause_menu.showPauseMenu();
                         paused =true;
                    }}
        }
    }

    private void toucheRelacher(KeyEvent event) {
        switch (event.getCode()) {
                    case LEFT -> {toucheGauche = false; toucheGauche2=false; }
                    case RIGHT -> {toucheDroite = false; toucheDroite2=false;}
                    case Q -> {toucheGauche = false; toucheGauche1=false; }      
                    case D -> {toucheDroite = false; toucheDroite1=false;}
                    case SPACE -> spaceKeyFocused = false;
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
    public void updateSave() {
        
        try {
            currentSave = SaveManager.loadProgression(savePath);
        }
        catch(RuntimeException e) {
        }
    }
    public String getSavePath() {
        return savePath;
    }
    public void setSavePath(String savePath) {
        this.savePath = savePath;
    }
    public Game getCurrentGame() {
        return currentGame;
    }
}
