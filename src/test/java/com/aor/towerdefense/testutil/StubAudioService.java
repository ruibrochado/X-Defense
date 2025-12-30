package com.aor.towerdefense.testutil;

import com.aor.towerdefense.audio.AudioService;

public class StubAudioService implements AudioService {
    public String lastLoopResource = null;
    public boolean stopped = false;
    private int volume;

    public StubAudioService(int initialVolume) {
        this.volume = initialVolume;
    }

    @Override
    public void playLoop(String resourcePath) {
        lastLoopResource = resourcePath;
    }

    @Override
    public void stop() {
        stopped = true;
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public void setVolume(int volume0to100) {
        this.volume = volume0to100;
    }
}
