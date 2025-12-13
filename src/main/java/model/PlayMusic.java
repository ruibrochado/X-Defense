package model;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class PlayMusic {
    private static Clip clip;

    public static void main(String[] args){
        PlayMusic(Music.MUSIC1);

        try {
            Thread.sleep(Long.MAX_VALUE);
        } catch (InterruptedException ignored) {}
    }

    public static void PlayMusic(Music music){
        try {
            java.net.URL url = music.getURL();
            if (url == null) {
                throw new java.io.FileNotFoundException("Resource not found: " + music.getResourcePath());
            }

            AudioInputStream audioInput = AudioSystem.getAudioInputStream(url);

            clip = AudioSystem.getClip();
            clip.open(audioInput);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
