                package org.openjfx;


                public class SonEffets extends Son {
                    private Audio audio;

                    public SonEffets(Audio audio) {
                        this.audio = audio;
                        this.volume = 0.5;  // Volume par défaut pour les effets sonores
                    }



                    @Override
                    protected void onVolumeChange() {
                        super.onVolumeChange();
                        
                        audio.setSEVolume(volume);
                    }



                    public void playSoundEffect(String s) {
                        audio.playSoundEffect(s);
                    }
                }
