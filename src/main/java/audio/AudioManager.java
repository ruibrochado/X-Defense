package audio;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

public class AudioManager {
    private static final String MUSIC_PATH = "/music/music1.wav";

    private static Clip clip;
    private static int volume = 75;
    private static boolean started = false;

    private AudioManager() {}

    public static void PlayMusic(){
        if (clip != null && clip.isOpen()) return;

        stopMusic();

        try {
            java.net.URL url = AudioManager.class.getResource(MUSIC_PATH);
            if (url == null) {
                throw new java.io.FileNotFoundException("Resource not found: " + MUSIC_PATH);
            }

            //avoid leaks
            try (AudioInputStream audioInput = AudioSystem.getAudioInputStream(url)) {
                clip = AudioSystem.getClip();
                clip.open(audioInput);
            }

            started = true;
            applyVolume();

            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();
        }
        catch (Exception e) {
            e.printStackTrace();
            started = false;
        }
    }

    public static int getVolume(){
        return volume;
    }

    public static void setVolume(int newVolume){
        volume = Math.max(0, Math.min(100, newVolume));
        applyVolume();
    }

    public static void stopMusic() {
        started = false;

        if (clip == null) return;

        clip.stop();
        clip.flush();
        clip.close();
        clip = null;
    }

    private static void applyVolume() {
        if (clip == null || !clip.isOpen()) return;
        if (!clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) return;

        FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);

        float v = Math.max(0.0001f, volume / 100f);
        float dB = (float) (20.0 * Math.log10(v));

        // clamp to supported range
        dB = Math.max(gain.getMinimum(), Math.min(gain.getMaximum(), dB));
        gain.setValue(dB);
    }
}
