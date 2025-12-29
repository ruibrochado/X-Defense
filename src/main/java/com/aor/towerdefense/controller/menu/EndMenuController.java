package com.aor.towerdefense.controller.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.states.menu.ChooseMapMenuState;
import com.aor.towerdefense.states.Navigator;

import java.util.Objects;

public class EndMenuController {
    private final GUI gui;
    private final Navigator navigator;
    private final AudioService audio;

    public EndMenuController(GUI gui, Navigator navigator, AudioService audio) {
        this.gui = Objects.requireNonNull(gui, "gui");
        this.navigator = Objects.requireNonNull(navigator, "navigator");
        this.audio = Objects.requireNonNull(audio, "audio");
    }

    public void onQuit() {
        navigator.quit();
    }

    public void onBackToMapSelect() {
        navigator.changeState(new ChooseMapMenuState(gui, navigator, audio));
    }

    public void onResetCampaignAndBackToMapSelect() {
        navigator.resetCampaign();
        onBackToMapSelect();
    }
}
