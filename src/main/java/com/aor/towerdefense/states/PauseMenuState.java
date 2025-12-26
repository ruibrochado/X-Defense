package com.aor.towerdefense.states;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.Button;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.gui.MouseClickListener;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.MenuImages;
import com.aor.towerdefense.viewer.menu.PauseMenuViewer;

import java.io.IOException;

public class PauseMenuState extends StateWithButtons implements MouseClickListener {
    private final PauseMenuViewer viewer;

    public PauseMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);

        try {
            this.viewer = new PauseMenuViewer(MenuImages.PAUSE, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        //resume game
        Button resumegameBtn = new Button(new Position(40, 18), "RESUME LEVEL", () -> {
            navigator.popState();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(resumegameBtn);

        //change map
        Button changemapBtn = new Button(new Position(40, 21), "RESTART/CHANGE MAP", () -> {
            navigator.changeState(new ChooseMapMenuState(gui, navigator, audio));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(changemapBtn);

        //options
        Button optionsBtn = new Button(new Position(40, 24), "OPTIONS", () -> {
            navigator.pushState(new OptionsMenuState(gui, navigator, audio));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(optionsBtn);

        //exit game
        Button exitgameBtn = new Button(new Position(40, 27), "EXIT GAME", () -> {
            navigator.quit();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(exitgameBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw(gui);
    }

    /*
    @Override
    public void onMouseClick(Position mousePosition) {
        handleButtonsClick(mousePosition);
    }
    */

    @Override
    public void keyPressed(GUI.ACTION action) {

        //temporary implementation
        switch (action) {
            case PAUSE -> navigator.popState();
            default -> {
            }
        }
    }
}
