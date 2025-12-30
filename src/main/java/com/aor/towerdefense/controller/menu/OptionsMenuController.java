package com.aor.towerdefense.controller.menu;

import com.aor.towerdefense.audio.AudioService;

import java.util.Objects;

public class OptionsMenuController {
    private final AudioService audio;
    private int volume;

    public OptionsMenuController(AudioService audio) {
        this.audio = Objects.requireNonNull(audio, "audio");
        this.volume = audio.getVolume();
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int newVolume) {
        volume = Math.max(0, Math.min(100, newVolume));
        audio.setVolume(volume);
    }

    public void increase() {
        setVolume(volume + 1);
    }

    public void decrease() {
        setVolume(volume - 1);
    }
}
