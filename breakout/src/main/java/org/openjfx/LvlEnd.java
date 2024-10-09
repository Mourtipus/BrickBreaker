package org.openjfx;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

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
        endLayout.setStyle(" -fx-background-color:black; -fx-padding: 20; -fx-alignment: center;");
                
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
        System.out.println(currentGame.isOver());
        
        Label score = new Label("score :"+currentGame.getScore());
        score.setTextFill(Color.WHITE);
        score.setFont(Font.font(20));

        VBox buttonLayout = new VBox(10);
        buttonLayout.setAlignment(Pos.CENTER); // Centrer le contenu 

        Button rePlayButton = new Button("Rejouer");
        rePlayButton.setOnAction(e -> gameApp.startGame());
        rePlayButton.setStyle("-fx-font-size: 24px; -fx-text-fill: black;");

        Button menuButton = new Button("Menu");
        menuButton.setOnAction(e -> retourMenu());
        menuButton.setStyle("-fx-font-size: 24px; -fx-text-fill: black;");

        textLayout.getChildren().addAll(title,score);

        buttonLayout.getChildren().addAll(rePlayButton, menuButton);

        endLayout.getChildren().addAll(textLayout, buttonLayout);

        endLayout.setAlignment(Pos.CENTER); // Centrer tout le contenu

        Scene endScene = new Scene(endLayout, Window.width, Window.height); // c le window
        fenetre.setScene(endScene);
        fenetre.setTitle(" BreakOut");
        fenetre.show();
        currentGame.resetGame();}
    }

    private void retourMenu(){
        Menu menu = new Menu(fenetre,gameApp);

    }



}
