package org.openjfx.menus;
import javafx.animation.ScaleTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.IOException;

import org.openjfx.*;
import org.openjfx.level.*;
import org.openjfx.gamecore.*;


public class SelecteurMulti {
   
    private Stage fenetre;
    private BreakOut gameApp;

    public SelecteurMulti(Stage fenetre, BreakOut gameApp) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
    }

    public void showSelecteur() {
       
        VBox mainLayout = new VBox(30); 
        mainLayout.setAlignment(Pos.CENTER); 
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #ffcc00, #ff6600);"); 
    
        
        Label title = new Label("Select level");
        title.setStyle("-fx-font-size: 36px; -fx-text-fill: white;");
        title.setAlignment(Pos.CENTER); 
        mainLayout.getChildren().add(title); 
    
        // Hbox c'est horizontal box pour disposer horizontalement les bouton
        HBox row1 = new HBox(20);
        HBox row2 = new HBox(20); 
        HBox row3 = new HBox(20);
    
        row1.setAlignment(Pos.CENTER);
        row2.setAlignment(Pos.CENTER);
        row3.setAlignment(Pos.CENTER);
    
        
        Button levelButton1 = StyleBoutton("Level 1");
        levelButton1.setOnAction(e -> gameApp.startGame(new GameMulti(new BasicLevel(12, 5,true)),new GameMulti(new BasicLevel(12, 5,true))));
        row1.getChildren().add(levelButton1); // on ajoute à la première ligne etc..
    
        Button levelButton2 = StyleBoutton("Level 2");
        levelButton2.setOnAction(e -> gameApp.startGame(new GameMulti(new BasicLevel(12, 6,true)),new GameMulti(new BasicLevel(12, 6,true))));
        row1.getChildren().add(levelButton2); 
    
        Button levelButton3 = StyleBoutton("Level 3");
        levelButton3.setOnAction(e -> gameApp.startGame(new GameMulti(new BasicLevel(12, 7,true)),new GameMulti(new BasicLevel(12, 7,true))));
        row1.getChildren().add(levelButton3); 
    
        Button levelButton4 = StyleBoutton("Level 4");
        levelButton4.setOnAction(e -> gameApp.startGame(new GameMulti(new BasicLevel(12, 8,true)),new GameMulti(new BasicLevel(12, 8,true))));
        row2.getChildren().add(levelButton4); // on ajoute à la deuxième ligne etc..
    
        Button levelButton5 = StyleBoutton("Level 5");
        levelButton5.setOnAction(e -> gameApp.startGame(new GameMulti(new BasicLevel(12, 9,true)),new GameMulti(new BasicLevel(12, 9,true))));
        row2.getChildren().add(levelButton5); 
    
        Button levelButton6 = StyleBoutton("Level 6");
        levelButton6.setOnAction(e -> gameApp.startGame(new GameMulti(new BasicLevel(12, 10,true)),new GameMulti(new BasicLevel(12, 10,true))));
        row2.getChildren().add(levelButton6); 
    
        Button levelButton7 = StyleBoutton("Level 7");
        levelButton7.setOnAction(e -> gameApp.startGame(new GameMulti(new BasicLevel(12, 11,true)),new GameMulti(new BasicLevel(12, 11,true))));
        row3.getChildren().add(levelButton7); // on ajoute à la troisième ligne etc..
    
        Button levelButton8 = StyleBoutton("Level 8");
        levelButton8.setOnAction(e -> gameApp.startGame(new GameMulti(new BasicLevel(12, 12,true)),new GameMulti(new BasicLevel(12, 12,true))));
        row3.getChildren().add(levelButton8); 
    
        Button levelButton9 = StyleBoutton("Level 9");
        levelButton9.setOnAction(e -> gameApp.startGame(new GameMulti(new BasicLevel(12, 13,true)),new GameMulti(new BasicLevel(12, 13,true))));
        row3.getChildren().add(levelButton9); 
    
        mainLayout.getChildren().addAll(row1, row2, row3);
    
        Button playCustomLevelButton = StyleBoutton("Custom Level");
        playCustomLevelButton.setOnAction(event -> selectLevelAndStartGame());
    
        Button helpButton = StyleBoutton("Help");
        Label helpText = new Label("Instructions sur la customisation \n blablablablab \n blablablabalbalabalbal \n oubaevkebvkjdbskvbakzvbizvbi"); // Texte 
        helpText.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        helpText.setVisible(false); //le visibilité du texte pour qu'on voit pas au début
    

        helpButton.setOnMouseEntered(e -> {
            helpText.setVisible(true); // Affiche le texte quand le souris passe dussus
        });
        helpButton.setOnMouseExited(e -> {
            helpText.setVisible(false); // Masque le texte quand la souris s'en va
        });
    
        HBox buttonBox = new HBox(20);
        buttonBox.setAlignment(Pos.CENTER); 
        buttonBox.getChildren().addAll(playCustomLevelButton, helpButton); 
        mainLayout.getChildren().addAll(buttonBox, helpText); 
    

        Scene scene = new Scene(mainLayout, Window.width, Window.height);
        fenetre.setScene(scene);
        fenetre.setTitle("Breakout");
        fenetre.show();
    }
    
    private void selectLevelAndStartGame() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Text file", "*.txt")
        );
        File selectedFile = fileChooser.showOpenDialog(fenetre);
        try {
            LevelFromFile newLevel = new LevelFromFile(selectedFile,true);
            gameApp.startGame(new GameMulti(newLevel),new GameMulti(newLevel));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    


    private Button StyleBoutton(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-font-size: 24px; " +
                         "-fx-text-fill: white; " +
                         "-fx-background-color: rgba(0, 0, 0, 0.7); " +
                         "-fx-padding: 10; " +
                         "-fx-border-radius: 10; " +
                         "-fx-background-radius: 10; " +
                         "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0, 0, 0);");

        // Quand la souris entre sur le bouton
        button.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), button);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();

            button.setStyle("-fx-font-size: 24px; " +
                             "-fx-text-fill: white; " +
                             "-fx-background-color: rgba(255, 100, 0, 0.8); " +
                             "-fx-padding: 10; " +
                             "-fx-border-radius: 10; " +
                             "-fx-background-radius: 10; " +
                             "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.8), 15, 0, 0, 0);");
        });

        button.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), button);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();

            button.setStyle("-fx-font-size: 24px; " +
                             "-fx-text-fill: white; " +
                             "-fx-background-color: rgba(0, 0, 0, 0.7); " +
                             "-fx-padding: 10; " +
                             "-fx-border-radius: 10; " +
                             "-fx-background-radius: 10; " +
                             "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0, 0, 0);");
        });

        return button;
    }
}

