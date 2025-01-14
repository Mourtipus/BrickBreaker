package org.openjfx.soundmanagement;
import java.io.File;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class Audio {
    private MediaPlayer musicPlayer;
    private MediaPlayer sePlayer;
    private double musicVolume = 0.05;
    private double SEVolume = 0.2;
    private static Audio instance;
    
    
    public void playMusic(String filePath) {
        if (musicPlayer != null && musicPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
            return;
        }
        String path = getClass().getResource(filePath).toExternalForm();
        Media media = new Media(path);
        musicPlayer = new MediaPlayer(media);
        musicPlayer.setVolume(musicVolume);
        musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        musicPlayer.play();
    }
    public void playSoundEffect(String filePath) {
        String path = getClass().getResource(filePath).toExternalForm();
        Media media = new Media(path);
        sePlayer = new MediaPlayer(media);
        sePlayer.setVolume(SEVolume);
        sePlayer.play();
    }
    

    public void stopMusic() {
        if(musicPlayer!=null){
        musicPlayer.stop();
        musicPlayer = null;
        }
    }

    public void setMusicVolume(double volume){
        this.musicVolume = volume;
        if(musicPlayer!=null){
            musicPlayer.setVolume(volume);  //setVolume provient de MediaPlayer
        }
    }
    public void setSEVolume(double volume){
        this.SEVolume = volume;
        if(sePlayer!=null){
            sePlayer.setVolume(volume);  //setVolume provient de MediaPlayer
        }
    }

    public double getMusicVolume(){
        return musicVolume;
    }
    public double getSEVolume(){
        return SEVolume;
    }
    public static Audio getInstance(){
        if(instance == null){
            instance = new Audio();
        }
        return instance;
    }
}


    

   

    
