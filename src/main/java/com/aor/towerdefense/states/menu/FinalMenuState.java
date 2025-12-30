package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.controller.menu.EndMenuController;
import com.aor.towerdefense.gui.widgets.Button;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.states.StateWithButtons;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.FinalMenuViewer;
import com.aor.towerdefense.viewer.menu.MenuImages;

import java.io.IOException;

public class FinalMenuState extends StateWithButtons {
    private final FinalMenuViewer finalmenuviewer;
    private final EndMenuController controller;

    public FinalMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);

        try {
            this.finalmenuviewer = new FinalMenuViewer(MenuImages.FINAL, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        this.controller = new EndMenuController(gui, navigator, audio);
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button tryAgainBtn = new Button(new Position(40, 29), "TRY AGAIN", () -> {
            controller.onResetCampaignAndBackToMapSelect();
        }, Color.WHITE, Color.BLUE1);
        buttonManager.addButton(tryAgainBtn);

        Button quitBtn = new Button(new Position(42, 31), "QUIT", () -> {
            controller.onQuit();
        }, Color.WHITE, Color.BLUE1);
        buttonManager.addButton(quitBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        finalmenuviewer.draw(gui);
    }
}
