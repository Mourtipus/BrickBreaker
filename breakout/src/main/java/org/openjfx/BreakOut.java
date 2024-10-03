package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {

    private static final int width = 1024;
	private static final int height = 768;
    private boolean gameStarted = false;
    private final int brickRows = 5;
    private final int brickCols = 12;
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private boolean[][] bricks = new boolean[brickRows][brickCols];
    private int score = 0;
    
    Ball ball = new Ball(width / 2, height / 2);
    Racket racket = new Racket(width / 2., height - 40);

    @Override
    public void start(Stage stage) throws Exception {

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
		tl.setCycleCount(Timeline.INDEFINITE);

		canvas.setOnMouseMoved(e ->  racket.setxPos(e.getX()));
		canvas.setOnMouseClicked(e ->  gameStarted = true);

        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout");
        stage.setScene(new Scene(new StackPane(canvas)));

        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = true; // Toutes les briques sont présentes au début
            }
        }
        
        stage.show();
        tl.play();
    }

    // Boucle de jeu qui s'execute plusieurs fois par secondes (à toutes les frames)
    private void run(GraphicsContext gc) {
		gc.setFill(Color.BLACK); 
		gc.fillRect(0, 0, width, height);
		gc.setFill(Color.WHITE);
		gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);
        
		if(gameStarted) {
            gc.fillText("Score: " + score, width/2, height/2);

			ball.move();

			gc.fillOval(ball.getxPos(), ball.getyPos(), ball.getSize(), ball.getSize());
            // collision mur
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (bricks[i][j]) {
                        double brickX = j * (brickWidth + 5);
                        double brickY = i * (brickHeight + 5);
                        gc.setFill(Color.BLUE);
                        gc.fillRect(brickX, brickY, brickWidth, brickHeight);
                    }
                }
            }
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (bricks[i][j]) {
                        double brickX = j * (brickWidth + 5);
                        double brickY = i * (brickHeight + 5);
            
                        if (ball.getxPos() + ball.getSize() >= brickX &&
                            ball.getxPos() <= brickX + brickWidth &&
                            ball.getyPos() + ball.getSize() >= brickY &&
                            ball.getyPos() <= brickY + brickHeight) {
            
                            ball.invertDirectionY(); 
                            bricks[i][j] = false; 
                            score += 10; 
                        }
                    }
                }
            }
            
            if (ball.getxPos() <= 0 || ball.getxPos() >= width - ball.getSize()) {
                ball.invertDirectionX();
            }
            
            if (ball.getyPos() <= 0) {
                ball.invertDirectionY();
            }
            
            if (ball.getyPos() > height) {
                gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
            }
            // collision raquette
            if (racket.isCollidingBall(ball)) {
                ball.invertDirectionY();
            }
            
            if (ball.getyPos() > racket.getyPos())
                {
                    gameStarted=false;
                    for (int i = 0; i < brickRows; i++) {
                        for (int j = 0; j < brickCols; j++) {
                            bricks[i][j] = true; // Toutes les briques sont présentes au début
                        }
                    }
                    score = 0;
                }

		} else {
			gc.setStroke(Color.YELLOW);
			gc.setTextAlign(TextAlignment.CENTER);
			gc.strokeText("Click to Start", width / 2, height / 2);
			ball.setxPos(width / 2);
			ball.setyPos(height / 2);
		}
        
		
		gc.fillRect(racket.getxPos() - racket.getWidth()/2, racket.getyPos() - racket.getHeight()/2, racket.getWidth(), racket.getHeight());
	}

    public static void main(String[] args) {
        launch(args);
    }

}
