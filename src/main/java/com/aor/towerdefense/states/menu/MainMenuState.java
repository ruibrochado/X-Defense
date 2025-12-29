package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.controller.menu.MainMenuController;
import com.aor.towerdefense.gui.widgets.Button;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.states.StateWithButtons;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.MainMenuViewer;

import java.io.IOException;

public class MainMenuState extends StateWithButtons {
    private final MainMenuViewer viewer;
    private final MainMenuController controller;

    public MainMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);
        this.viewer = new MainMenuViewer(gui);
        this.controller = new MainMenuController(gui, navigator, audio);
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button playBtn = new Button(new Position(40, 20), "PLAY", () -> {
            controller.onPlay();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(playBtn);

        Button optionsBtn = new Button(new Position(40, 24), "OPTIONS", () -> {
            controller.onOptions();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(optionsBtn);

        Button quitBtn = new Button(new Position(40, 28), "EXIT GAME", () -> {
            controller.onQuit();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(quitBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw();
    }
}
