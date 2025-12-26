package com.aor.towerdefense.states;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.Button;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.PreGameMenuViewer;

import java.io.IOException;

public class PreGameMenuState extends StateWithButtons {
    private final PreGameMenuViewer viewer;

    public PreGameMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);
        this.viewer = new PreGameMenuViewer(gui);

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button startBtn = new Button(new Position(40, 30), "CHOOSE MENU", () -> {
            navigator.changeState(new ChooseMapMenuState(gui, navigator, audio));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(startBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        //temporary implementation
        switch (action) {
            default -> {
            }
        }
    }
}
