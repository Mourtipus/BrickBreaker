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

import java.io.File;
import java.io.IOException;

import org.openjfx.*;
import org.openjfx.gamecore.*;
import org.openjfx.level.LevelFromFile;



public class LvlEnd {
    private Game currentGame;
    private GameMulti game1;
    private GameMulti game2;
    private Stage fenetre;
    private BreakOut gameApp;
    private boolean multi;
    private Selecteur selecteur;

    public LvlEnd(Stage fenetre, BreakOut gameApp) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        showEnd();
    }

    public LvlEnd(Stage fenetre, BreakOut gameApp, Game current,Selecteur selecteur) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        this.currentGame = current;
        this.multi = false;
        this.selecteur = Selecteur.getInstance(fenetre, gameApp);
        showEnd();
    }

    public LvlEnd(Stage fenetre, BreakOut gameApp, GameMulti game1, GameMulti game2) {
        this.fenetre = fenetre;
        this.gameApp = gameApp;
        this.game1 = game1;
        this.game2 = game2;
        this.multi = true;
        showEnd();
    }

    public void showEnd() {
        if (!multi) {

            if (currentGame.isOver()) {

                VBox endLayout = new VBox(20);
                endLayout.setStyle("-fx-background-image: url('org/openjfx/image/biblio.jpg');" +"-fx-background-size: stretch;" +"-fx-background-repeat: no-repeat;" +"-fx-background-position: center;");

                // Text
                VBox textLayout = new VBox(30);
                textLayout.setAlignment(Pos.CENTER);
                Label title;
                if (currentGame.victoire()) {
                    title = new Label("VICTOIRE");
                } else {
                    title = new Label("DEFAITE");
                }
                title.getStyleClass().add("font-titre");

                Label score = new Label("score :" + currentGame.getScore());
                score.getStyleClass().add("font-titre3");

                VBox buttonLayout = new VBox(10);
                buttonLayout.setAlignment(Pos.CENTER); // Centrer le contenu

                Button saveScoreButton = StyleBoutton("Sauvegarder le score");
                saveScoreButton.getStyleClass().add("font-titre");
                saveScoreButton.setOnAction(e -> {
                    saveScoreButton.setDisable(true);
                    currentGame.saveScore();
                });

                Button menuButton = StyleBoutton("Menu");
                menuButton.getStyleClass().add("font-titre");
                menuButton.setOnAction(e -> {
                    
                    Audio.getInstance().playMusic("/musique/fond1.mp3");
                    retourMenu();
            });

            Button saveProgressionButton = StyleBoutton("Sauvegarder la progression");
            saveProgressionButton.getStyleClass().add("font-titre");
            saveProgressionButton.setOnAction(e -> {
                saveProgressionButton.setDisable(true);
                currentGame.saveProgression();
                // met a jour la sauvegarde dans l'appli de jeu
                gameApp.updateSave();
            });

                textLayout.getChildren().addAll(title, score);

                Button rePlayButton = StyleBoutton("Rejouer");
                rePlayButton.getStyleClass().add("font-titre");

                rePlayButton.setOnAction(e -> {
                    
                    Audio.getInstance().playMusic("/musique/fond1.mp3");
                    gameApp.startGame(new Game(currentGame.getLevel(), selecteur.getLvlnumber(), gameApp.getSavePath()));
                });


                if(currentGame.victoire()){
                    Button nextButton = StyleBoutton("Suivant");
                    nextButton.getStyleClass().add("font-titre");
                    nextButton.setOnAction(e -> {
                        int nextLevel = selecteur.getLvlnumber() + 1;
                        String levelFilePath = "src/main/resources/org/openjfx/customLevel/level" + nextLevel + ".txt";
                        File fileChooser = new File(levelFilePath);
                        if (!fileChooser.exists()) {
                            System.out.println("Niveau suivant introuvable : " + levelFilePath);
                            return;
                        }
                        try {
                            LevelFromFile level = new LevelFromFile(fileChooser,false);
                            gameApp.startGame(new Game(level, selecteur.getLvlnumber() + 1, gameApp.getSavePath()));
                            selecteur.setLvlnumber(nextLevel);
                        } catch (IOException e1) {
                            throw new RuntimeException(e1);
                        }catch (InvalidFormatException ex) {
                            System.err.println("Validation failed :"+ ex.getMessage());
                        }
                    });
                    buttonLayout.getChildren().addAll(nextButton, rePlayButton, saveProgressionButton ,menuButton);
                }else{
                    buttonLayout.getChildren().addAll(rePlayButton, saveScoreButton ,menuButton);
                    }



                endLayout.getChildren().addAll(textLayout, buttonLayout);

                endLayout.setAlignment(Pos.CENTER); // Centrer tout le contenu

                Scene endScene = new Scene(endLayout, Window.width, Window.height); 
                endScene.getStylesheets().add("org/openjfx/styles.css");
                fenetre.setScene(endScene);
                fenetre.setTitle(" BreakOut");
                fenetre.show();
                currentGame.resetGame();
            }
        }else{
            if (game1.isOver()&&game2.isOver()) {

                VBox endLayout = new VBox(20);
                endLayout.setStyle(
                        "-fx-background-image: url('file:src/main/resources/org/openjfx/image/biblio.jpg');" +"-fx-background-size: cover;" +"-fx-background-repeat: no-repeat;" +"-fx-background-position: center;");

                // Text
                VBox textLayout = new VBox(30);
                textLayout.setAlignment(Pos.CENTER);
                Label title;
                if (game1.victoire()&&!game2.victoire()) {
                    title = new Label("Victoire du joueur 1");
                } else if(!game1.victoire()&&game2.victoire()){
                    title = new Label("Victoire du joueur 2");
                }
                else if(game1.victoire()&&game2.victoire()){
                    title = new Label("Egalité");
                }else{
                    if(game1.getScore()==game2.getScore()){
                        title = new Label("Egalité");
                    }else if(game1.getScore()>game2.getScore()){
                        title = new Label("Victoire du joueur 1");
                    }else{
                        title = new Label("Victoire du joueur 2");
                    }
                }
                title.setTextFill(Color.WHITE);
                title.setFont(Font.font(40));

                Label score1 = new Label("score du joueur 1:" + game1.getScore());
                Label score2 = new Label("score du joueur 2:" + game2.getScore());
                score1.setTextFill(Color.WHITE);
                score1.setFont(Font.font(20));
                score2.setTextFill(Color.WHITE);
                score2.setFont(Font.font(20));

                VBox buttonLayout = new VBox(10);
                buttonLayout.setAlignment(Pos.CENTER); // Centrer le contenu

                Button menuButton = StyleBoutton("Menu");
                menuButton.setOnAction(e -> {
                    Audio.getInstance().playMusic("/musique/fond1.mp3");
                    System.out.println("test");
                    retourMenu();
                });

                textLayout.getChildren().addAll(title, score1,score2);

                Button rePlayButton = StyleBoutton("Rejouer");

                rePlayButton.setOnAction(e -> {
                    
                    gameApp.startGame(new GameMulti(game1.getLevel()),new GameMulti(game2.getLevel()));
                });

                buttonLayout.getChildren().addAll(rePlayButton, menuButton);

                endLayout.getChildren().addAll(textLayout, buttonLayout);

                endLayout.setAlignment(Pos.CENTER); // Centrer tout le contenu

                Scene endScene = new Scene(endLayout, Window.width, Window.height); // c le window
                fenetre.setScene(endScene);
                fenetre.setTitle(" BreakOut");
                fenetre.show();
                game1.resetGame();
                game2.resetGame();
                
            }
        }
    }

    private Button StyleBoutton(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-font-size: 24px; " + "-fx-text-fill: white; "
                + "-fx-background-color: rgba(0, 0, 0, 0.7); " + "-fx-padding: 10; " + "-fx-border-radius: 10; "
                + "-fx-background-radius: 10; " + "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0, 0, 0);");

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

            button.setStyle(
                    "-fx-font-size: 24px; " + "-fx-text-fill: white; " + "-fx-background-color: rgba(0, 0, 0, 0.7); "
                            + "-fx-padding: 10; " + "-fx-border-radius: 10; " + "-fx-background-radius: 10; "
                            + "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0, 0, 0);");
        });

        return button;
    }

    private void retourMenu() {
        
        gameApp.showMenu();

    }

}
