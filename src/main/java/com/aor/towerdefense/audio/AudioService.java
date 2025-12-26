package com.aor.towerdefense.audio;

public interface AudioService {
    void playLoop(String resourcePath);

    void stop();

    int getVolume();

    void setVolume(int volume0to100);
}
