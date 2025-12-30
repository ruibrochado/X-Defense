package com.aor.towerdefense.controller.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.states.menu.ChooseMapMenuState;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.states.menu.OptionsMenuState;

import java.util.Objects;

public class PauseMenuController {
    private final GUI gui;
    private final Navigator navigator;
    private final AudioService audio;

    public PauseMenuController(GUI gui, Navigator navigator, AudioService audio) {
        this.gui = Objects.requireNonNull(gui, "gui");
        this.navigator = Objects.requireNonNull(navigator, "navigator");
        this.audio = Objects.requireNonNull(audio, "audio");
    }

    public void onResume() {
        navigator.popState();
    }

    public void onRestartOrChangeMap() {
        navigator.changeState(new ChooseMapMenuState(gui, navigator, audio));
    }

    public void onOptions() {
        navigator.pushState(new OptionsMenuState(gui, navigator, audio));
    }

    public void onQuit() {
        navigator.quit();
    }
}
