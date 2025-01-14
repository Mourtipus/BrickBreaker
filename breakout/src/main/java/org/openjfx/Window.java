package org.openjfx;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;

import org.openjfx.bricks.*;
import org.openjfx.powerups.*;
import org.openjfx.*;
import org.openjfx.level.*;
import org.openjfx.gamecore.*;

public class Window {

    public static final int width = 1024;
    public static final int height = 768;

    public Window() {

    }

    public void setupStage(Stage stage, Canvas canvas) {
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout");
        stage.setScene(new Scene(new StackPane(canvas)));
        stage.setFullScreen(true);
        stage.show();
    }

    public void setupStage(Stage stage, Canvas canvas, Canvas canvas2) {
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout");
        HBox hbox = new HBox(20);
        hbox.getChildren().addAll(canvas, canvas2);

        StackPane sp = new StackPane();
        sp.getChildren().add(hbox);

        //pour que les canvas restent bien centrés en full screen
        hbox.setStyle("-fx-alignment: center;");
        hbox.prefWidthProperty().bind(sp.widthProperty());
        hbox.prefHeightProperty().bind(sp.heightProperty());

        stage.setScene(new Scene(sp));
        stage.setFullScreen(true);
        stage.show();
    }
}
