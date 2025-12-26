package com.aor.towerdefense.states;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.Button;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.GameOverMenuViewer;
import com.aor.towerdefense.viewer.menu.MenuImages;

import java.io.IOException;

public class GameOverMenuState extends StateWithButtons {
    private final GameOverMenuViewer viewer;

    public GameOverMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);

        try {
            this.viewer = new GameOverMenuViewer(MenuImages.GAMEOVER, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button playBtn = new Button(new Position(40, 21), "PLAY AGAIN", () -> {
            navigator.changeState(new ChooseMapMenuState(gui, navigator, audio));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(playBtn);

        Button quitBtn = new Button(new Position(43, 24), "QUIT", () -> {
            navigator.quit();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(quitBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw(gui);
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
