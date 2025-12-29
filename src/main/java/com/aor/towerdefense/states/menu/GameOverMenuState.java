package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.controller.menu.EndMenuController;
import com.aor.towerdefense.gui.widgets.Button;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.states.StateWithButtons;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.GameOverMenuViewer;
import com.aor.towerdefense.viewer.menu.MenuImages;

import java.io.IOException;

public class GameOverMenuState extends StateWithButtons {
    private final GameOverMenuViewer viewer;
    private final EndMenuController controller;

    public GameOverMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);

        try {
            this.viewer = new GameOverMenuViewer(MenuImages.GAMEOVER, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        this.controller = new EndMenuController(gui, navigator, audio);
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button playBtn = new Button(new Position(40, 21), "PLAY AGAIN", () -> {
            controller.onBackToMapSelect();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(playBtn);

        Button quitBtn = new Button(new Position(43, 24), "QUIT", () -> {
            controller.onQuit();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(quitBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw(gui);
    }
}
