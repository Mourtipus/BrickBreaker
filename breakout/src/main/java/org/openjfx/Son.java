package org.openjfx;

import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class Son {

    protected double volume = 0.5;  // Volume par défaut

    public VBox getControls() {
        VBox layout = new VBox(10);

        // Label pour décrire le slider
        Label volumeLabel = new Label("Volume");
        volumeLabel.setTextFill(Color.WHITE);
        volumeLabel.setFont(Font.font(20));

        // Slider pour le volume
        Slider volumeSlider = new Slider(0, 1, volume);
        
        volumeSlider.setBlockIncrement(0.1);

        // Lier l'action du slider au changement de volume
        volumeSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            volume = newValue.doubleValue();
            onVolumeChange();
        });

        layout.getChildren().addAll(volumeLabel, volumeSlider);
        return layout;
    }

    // Méthode à implémenter dans les sous-classes pour le traitement spécifique du changement de volume
    protected void onVolumeChange() {
        System.out.println("Nouveau volume général : " + volume);
        
    }
}
