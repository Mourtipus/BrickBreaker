// SonMusique.java
package org.openjfx;



public class SonMusique extends Son {

    private Audio audio;

    
    public SonMusique(Audio audio) {
        this.audio = audio;  
        this.volume = audio.getMusicVolume();  
    }

    @Override
    protected void onVolumeChange() {
        super.onVolumeChange();
        
        audio.setMusicVolume(volume);  
    }
}
