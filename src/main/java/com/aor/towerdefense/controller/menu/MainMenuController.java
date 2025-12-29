package com.aor.towerdefense.controller.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.states.menu.OptionsMenuState;
import com.aor.towerdefense.states.menu.PreGameMenuState;

import java.util.Objects;

public class MainMenuController {
    private final GUI gui;
    private final Navigator navigator;
    private final AudioService audio;

    public MainMenuController(GUI gui, Navigator navigator, AudioService audio) {
        this.gui = Objects.requireNonNull(gui, "gui");
        this.navigator = Objects.requireNonNull(navigator, "navigator");
        this.audio = Objects.requireNonNull(audio, "audio");
    }

    public void onPlay() {
        navigator.changeState(new PreGameMenuState(gui, navigator, audio));
    }

    public void onOptions() {
        navigator.pushState(new OptionsMenuState(gui, navigator, audio));
    }

    public void onQuit() {
        navigator.quit();
    }
}
