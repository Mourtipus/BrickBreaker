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

    @Override
    public void start(Stage stage) throws Exception {
        window = new Window();
        currentGame = new Game();

        Canvas canvas = new Canvas(Window.width, Window.height);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        canvas.setOnMouseMoved(mouseEvent -> currentGame.handleMouseMovementInput(mouseEvent));
        canvas.setOnMouseClicked(mouseEvent -> {
            if (currentGame.isOver()) {
                startNewGame();
            }
        });

        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);

        window.setupStage(stage, canvas);
        tl.play();
    }

    private void run(GraphicsContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, Window.width, Window.height);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));

        if (!currentGame.isOver()) {
            currentGame.run(gc);
        } else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Click to Restart", Window.width / 2, Window.height / 2);
        }
    }

    private void startNewGame() {
        currentGame = new Game();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
