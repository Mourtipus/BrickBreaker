package org.openjfx;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.StackPane;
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
        stage.show();
    }
}
