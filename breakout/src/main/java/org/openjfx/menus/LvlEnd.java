package org.openjfx.menus;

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

import java.text.NumberFormat.Style;

import org.openjfx.*;
import org.openjfx.gamecore.*;

public class LvlEnd {
    private Game currentGame;
    private Stage fenetre;
    private BreakOut gameApp; 
    private Menu menu;

    public LvlEnd(Stage fenetre, BreakOut gameApp){
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        showEnd();
    }

    public LvlEnd(Stage fenetre, BreakOut gameApp,Game current) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        this.currentGame=current;
        showEnd();
    }

    public void showEnd(){

        if(currentGame.isOver()){
            
            VBox endLayout = new VBox(20);        
            endLayout.setStyle("-fx-background-image: url('file:src/main/resources/org/openjfx/image/biblio.jpg');" +"-fx-background-size: cover;" +"-fx-background-repeat: no-repeat;" +"-fx-background-position: center;");
                    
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

            Button saveProgressionButton = StyleBoutton("Sauvegarder la progression");
            saveProgressionButton.setOnAction(e -> {
                saveProgressionButton.setDisable(true);
                currentGame.saveProgression();
            });
        

            Button menuButton = StyleBoutton("Menu");
            menuButton.setOnAction(e -> retourMenu());

            textLayout.getChildren().addAll(title,score);
          
            Button rePlayButton = StyleBoutton("Rejouer");
            rePlayButton.setOnAction(e -> gameApp.startGame(new Game(currentGame.getLevel())));

            buttonLayout.getChildren().addAll(rePlayButton, saveScoreButton);
            if(currentGame.victoire()) {
                buttonLayout.getChildren().add(saveProgressionButton);
            }
            buttonLayout.getChildren().add(menuButton);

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
