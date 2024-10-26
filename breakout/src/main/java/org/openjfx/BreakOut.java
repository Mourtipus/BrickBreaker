package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {

    private Window window;
    private Game currentGame;
    private Stage fenetre;
    private Menu menu;
    private LvlEnd end;
    private Timeline gameLoop; 

    @Override
    public void start(Stage stage) {
        this.fenetre = stage;
        window = new Window();

        // Afficher le menu
        
        menu = new Menu(fenetre, this);
        
    }

    public void startGame() {
        if (gameLoop != null) {
            gameLoop.stop(); 
        }
        currentGame = new Game();

        Canvas canvas = new Canvas(Window.width, Window.height);
        // Cette classe permet de dessiner des formes, des textes etc...
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Prise en charge des evenements de clics de la souris
		canvas.setOnMouseMoved(mouseEvent -> currentGame.handleMouseMovementInput(mouseEvent));
        // Si le bouton de la souris est cliqué aux coordonné du bouton restart et que la partie est terminée, relance une autre
		/*canvas.setOnMouseClicked(mouseEvent -> {*/
           // if(currentGame.isOver()) {/*&& mouseEvent.getX()>=(Window.width/2)-65 && mouseEvent.getX()<=(Window.width/2)+130 && mouseEvent.getY()>=(Window.height / 2)-35 && mouseEvent.getY()<=(Window.height/2)+60){*/
              //  startNewGame();
              //  LvlEnd end = new LvlEnd(fenetre, this);

                
         //   }
          //  System.out.print("truc");
            /*if(currentGame.isOver() /*&& mouseEvent.getX()>=(Window.width/2)-65 && mouseEvent.getX()<=(Window.width/2)+130 && mouseEvent.getY()>=(Window.height / 1.5)-35 && mouseEvent.getY()<=(Window.height/1.5)+60)){
          /*    menu.showMenu();
            } */
        //});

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
            currentGame.run(gc);
        }
        // Sinon on affiche l'écran de fin de partie
        else {
            
            end = new LvlEnd(fenetre, this,currentGame);
           // currentGame.setOver(false);

           
           /*  gc.setFont(Font.font(40));
            if(currentGame.victoire()){ //test si on a gagné ou perdu
                gc.fillText("VICTOIRE", Window.width/2, Window.height/4);
            }else{
                gc.fillText("DEFAITE", Window.width/2, Window.height/4);
            }
            gc.setFont(Font.font(25));
            gc.setFill(Color.MIDNIGHTBLUE);
            gc.fillRoundRect((Window.width/2)-65, (Window.height / 2)-35, 130, 60,30,15); //rectangle des boutons
            gc.fillRoundRect((Window.width/2)-65, (Window.height / 1.5)-35, 130, 60,30,15);
            gc.setFill(Color.WHITE);
            gc.setStroke(Color.RED);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Restart", Window.width / 2, Window.height / 2); //texte des boutons
            gc.strokeText("Menu", Window.width / 2, Window.height / 1.5);
            gc.fillText("Score: " + currentGame.getScore(), Window.width/2, Window.height/3);
*/
		}
	}

    public void startNewGame() {
        // recréé une nouvelle instance de game, ce qui réinitialise tous ses attributs
        currentGame = new Game();
    }


    public static void main(String[] args) {
        launch(args);
    }
}

