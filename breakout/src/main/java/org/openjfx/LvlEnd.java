package org.openjfx;

import java.lang.reflect.GenericSignatureFormatError;

import javafx.animation.ScaleTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

public class LvlEnd {
    private Game currentGame;
    private Game game2;
    private Stage fenetre;
    private BreakOut gameApp; 
    private Menu menu;
    private boolean multi;

    public LvlEnd(Stage fenetre, BreakOut gameApp){
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        showEnd();
    }

    public LvlEnd(Stage fenetre, BreakOut gameApp,Game current) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        this.currentGame=current;
        this.multi=false;
        showEnd();
    }

    public LvlEnd(Stage fenetre, BreakOut gameApp,Game current,Game game2) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        this.currentGame=current;
        this.game2=game2;
        this.multi=true;
        showEnd();
    }



    public void showEnd(){

        if(currentGame.isOver()){
            
            VBox endLayout = new VBox(20);        
            endLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #ffcc00, #ff6600); -fx-padding: 20; -fx-alignment: center;");
                    
            // Text
            VBox textLayout = new VBox(30);
            textLayout.setAlignment(Pos.CENTER);
            Label title;
            if(currentGame.victoire()){
                title = new Label("VICTOIRE");
            }else{
                title = new Label("DEFAITE");
            }
            title.setTextFill(Color.WHITE);
            title.setFont(Font.font(40));
            
            Label score = new Label("score :"+currentGame.getScore());
            score.setTextFill(Color.WHITE);
            score.setFont(Font.font(20));

            VBox buttonLayout = new VBox(10);
            buttonLayout.setAlignment(Pos.CENTER); // Centrer le contenu 

            Button saveScoreButton = StyleBoutton("Sauvegarder le score");
            saveScoreButton.setOnAction(e -> {
                saveScoreButton.setDisable(true);
                currentGame.saveScore();
            });
        

            Button menuButton = StyleBoutton("Menu");
            menuButton.setOnAction(e -> retourMenu());

            textLayout.getChildren().addAll(title,score);
          
            Button rePlayButton = StyleBoutton("Rejouer");
            if(multi){
                rePlayButton.setOnAction(e -> gameApp.startGame(new Game(currentGame.getLevel()),new Game(game2.getLevel())));
            }else{
            rePlayButton.setOnAction(e -> gameApp.startGame(new Game(currentGame.getLevel())));
            }

            buttonLayout.getChildren().addAll(rePlayButton, saveScoreButton ,menuButton);

            endLayout.getChildren().addAll(textLayout, buttonLayout);

            endLayout.setAlignment(Pos.CENTER); // Centrer tout le contenu

            Scene endScene = new Scene(endLayout, Window.width, Window.height); // c le window
            fenetre.setScene(endScene);
            fenetre.setTitle(" BreakOut");
            fenetre.show();
            currentGame.resetGame();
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

    private void retourMenu(){
        gameApp.showMenu();

    }



}
