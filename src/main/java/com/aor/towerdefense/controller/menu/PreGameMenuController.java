package com.aor.towerdefense.controller.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.states.menu.ChooseMapMenuState;
import com.aor.towerdefense.states.Navigator;

import java.util.Objects;

public class PreGameMenuController {
    private final GUI gui;
    private final Navigator navigator;
    private final AudioService audio;

    public PreGameMenuController(GUI gui, Navigator navigator, AudioService audio) {
        this.gui = Objects.requireNonNull(gui, "gui");
        this.navigator = Objects.requireNonNull(navigator, "navigator");
        this.audio = Objects.requireNonNull(audio, "audio");
    }

    public void onChooseMap() {
        navigator.changeState(new ChooseMapMenuState(gui, navigator, audio));
    }
}
