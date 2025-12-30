package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.controller.menu.PreGameMenuController;
import com.aor.towerdefense.gui.widgets.Button;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.states.StateWithButtons;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.PreGameMenuViewer;

import java.io.IOException;

public class PreGameMenuState extends StateWithButtons {
    private final PreGameMenuViewer viewer;
    private final PreGameMenuController controller;

    public PreGameMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);
        this.viewer = new PreGameMenuViewer(gui);
        this.controller = new PreGameMenuController(gui, navigator, audio);
        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button startBtn = new Button(new Position(40, 30), "CHOOSE MENU", () -> {
            controller.onChooseMap();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(startBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw();
    }
}
