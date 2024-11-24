// SonMusique.java
package org.openjfx;

import javafx.scene.media.MediaPlayer;

public class SonMusique extends Son {

    private MediaPlayer mediaPlayer;  // Média pour la musique

    // Constructeur modifié pour accepter un MediaPlayer
    public SonMusique(MediaPlayer mediaPlayer) {
        this.mediaPlayer = mediaPlayer;  // Passer le MediaPlayer
        this.volume = mediaPlayer.getVolume();  // Initialiser avec le volume actuel de la musique
    }

    @Override
    protected void onVolumeChange() {
        super.onVolumeChange();
        System.out.println("Nouveau volume de la musique : " + volume);
        // Ici, vous pouvez connecter votre gestionnaire audio pour ajuster le volume de la musique
        mediaPlayer.setVolume(volume);  // Appliquer le changement de volume au MediaPlayer
    }
}
