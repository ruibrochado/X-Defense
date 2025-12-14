package audio;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

public class AudioManager {
    private static Clip clip;
    private static int volume = 77;

    public static void main(String[] args){
        PlayMusic(MusicTrack.MUSIC1);

        try {
            Thread.sleep(Long.MAX_VALUE);
        } catch (InterruptedException ignored) {}
    }

    public static void PlayMusic(MusicTrack music){
        try {
            java.net.URL url = music.getURL();
            if (url == null) {
                throw new java.io.FileNotFoundException("Resource not found: " + music.getResourcePath());
            }

            AudioInputStream audioInput = AudioSystem.getAudioInputStream(url);

            clip = AudioSystem.getClip();
            clip.open(audioInput);

            applyVolume();

            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int getVolume(){
        return volume;
    }

    public static void setVolume(int newVolume){
        volume = Math.max(0, Math.min(100, newVolume));
        applyVolume();
    }

    public static void applyVolume() {
        FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);

        float v = volume / 100f;                 // 0..1
        float dB = (float) (20.0 * Math.log10(v)); // -inf..0

        // clamp to supported range
        dB = Math.max(gain.getMinimum(), Math.min(gain.getMaximum(), dB));

        gain.setValue(dB);
    }
}
