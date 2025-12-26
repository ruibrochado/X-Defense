package com.aor.towerdefense.states;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.Button;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.MenuImages;
import com.aor.towerdefense.viewer.menu.OptionsMenuViewer;

import java.io.IOException;

public class OptionsMenuState extends StateWithButtons {
    private final OptionsMenuViewer viewer;
    private int volume;

    public OptionsMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);

        try {
            this.viewer = new OptionsMenuViewer(MenuImages.OPTIONS, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        this.volume = audio.getVolume();

        //when everything is created/done, initialize buttons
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
            setVolume(volume - 1);
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(volumedownBtn);

        //volume up
        Button volumeupBtn = new Button(new Position(54, 22), "+", () -> {
            setVolume(volume + 1);
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(volumeupBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw(gui);
        viewer.drawVolumeBar(gui, volume);
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        switch (action) {
            default -> {
            }
        }
    }

    private void setVolume(int newVolume) {
        volume = Math.max(0, Math.min(100, newVolume));
        audio.setVolume(volume);
    }
}