package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.controller.menu.PauseMenuController;
import com.aor.towerdefense.gui.widgets.Button;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.gui.input.MouseClickListener;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.states.StateWithButtons;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.MenuImages;
import com.aor.towerdefense.viewer.menu.PauseMenuViewer;

import java.io.IOException;

public class PauseMenuState extends StateWithButtons implements MouseClickListener {
    private final PauseMenuViewer viewer;
    private final PauseMenuController controller;

    public PauseMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);

        try {
            this.viewer = new PauseMenuViewer(MenuImages.PAUSE, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        this.controller = new PauseMenuController(gui, navigator, audio);
        initButtons();
    }

    @Override
    protected void setupButtons() {
        //resume game
        Button resumegameBtn = new Button(new Position(40, 18), "RESUME LEVEL", () -> {
            controller.onResume();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(resumegameBtn);

        //change map
        Button changemapBtn = new Button(new Position(40, 21), "RESTART/CHANGE MAP", () -> {
            controller.onRestartOrChangeMap();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(changemapBtn);

        //options
        Button optionsBtn = new Button(new Position(40, 24), "OPTIONS", () -> {
            controller.onOptions();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(optionsBtn);

        //exit game
        Button exitgameBtn = new Button(new Position(40, 27), "EXIT GAME", () -> {
            controller.onQuit();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(exitgameBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw(gui);
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        if (action == GUI.ACTION.PAUSE) controller.onResume();
    }

}
