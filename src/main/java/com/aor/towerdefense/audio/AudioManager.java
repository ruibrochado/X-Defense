package com.aor.towerdefense.audio;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import java.net.URL;

public class AudioManager implements AudioService {
    private Clip clip;
    private int volume = 75;

    @Override
    public void playLoop(String resourcePath) {
        if (clip != null && clip.isOpen() && clip.isRunning()) return;

        stop();

        try {
            URL url = AudioManager.class.getResource(resourcePath);
            if (url == null) throw new IllegalStateException("Resource not found: " + resourcePath);

            try (AudioInputStream audioInput = AudioSystem.getAudioInputStream(url)) {
                clip = AudioSystem.getClip();
                clip.open(audioInput);
            }

            applyVolume();
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to play audio: " + resourcePath, e);
        }
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public void setVolume(int newVolume) {
        volume = Math.max(0, Math.min(100, newVolume));
        applyVolume();
    }

    @Override
    public void stop() {
        if (clip == null) return;
        clip.stop();
        clip.flush();
        clip.close();
        clip = null;
    }

    private void applyVolume() {
        if (clip == null || !clip.isOpen()) return;
        if (!clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) return;

        FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);

        float v = Math.max(0.0001f, volume / 100f);
        float dB = (float) (20.0 * Math.log10(v));

        dB = Math.max(gain.getMinimum(), Math.min(gain.getMaximum(), dB));
        gain.setValue(dB);
    }
}
