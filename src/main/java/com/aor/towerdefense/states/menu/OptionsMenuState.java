package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.controller.menu.OptionsMenuController;
import com.aor.towerdefense.gui.widgets.Button;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.states.StateWithButtons;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.MenuImages;
import com.aor.towerdefense.viewer.menu.OptionsMenuViewer;

import java.io.IOException;

public class OptionsMenuState extends StateWithButtons {
    private final OptionsMenuViewer viewer;
    private final OptionsMenuController volume;

    public OptionsMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);

        try {
            this.viewer = new OptionsMenuViewer(MenuImages.OPTIONS, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        this.volume = new OptionsMenuController(audio);
        initButtons();
    }

    @Override
    protected void setupButtons() {
        //back
        Button backBtn = new Button(new Position(43, 29), "BACK", () -> {
            navigator.popState();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(backBtn);

        //volume down
        Button volumedownBtn = new Button(new Position(35, 22), "-", () -> {
            volume.decrease();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(volumedownBtn);

        //volume up
        Button volumeupBtn = new Button(new Position(54, 22), "+", () -> {
            volume.increase();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(volumeupBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw(gui);
        viewer.drawVolumeBar(gui, volume.getVolume());
    }
}