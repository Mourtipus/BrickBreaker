package org.openjfx;

import javafx.scene.layout.VBox;

public class SonEffets extends Son {

    public SonEffets() {
        this.volume = 0.5;  // Volume par défaut pour les effets sonores
    }

    @Override
    protected void onVolumeChange() {
        super.onVolumeChange();
        System.out.println("Nouveau volume des effets sonores : " + volume);
        // Ici, vous pouvez connecter votre gestionnaire audio pour ajuster le volume des effets sonores
    }
}
