package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.game.SpriteViewer;

import java.io.IOException;

public class OptionsMenuViewer {
    private final Position origin;
    private MenuImages currentMenu;
    private SpriteViewer spriteViewer;

    public OptionsMenuViewer(MenuImages optionsMenu, Position origin) throws IOException {
        this.origin = origin;
        setMenu(optionsMenu);
    }

    public void setMenu(MenuImages newMenu) throws IOException {
        this.currentMenu = newMenu;
        this.spriteViewer = new SpriteViewer(newMenu.getResourcePath(), origin);
    }

    public MenuImages getCurrentMap() {
        return currentMenu;
    }

    public void draw(GUI gui) {
        spriteViewer.draw(gui);
    }

    public void drawVolumeBar(GUI gui, int volume) {
        final int barSize = 20;
        int filled = (volume * barSize) / 100;

        String bar = "█".repeat(filled) + "-".repeat(barSize - filled);
        String text = "[" + bar + "] " + volume + "%";

        Position titlePos = new Position(43, 18);
        Position barPos = new Position(35, 20);

        gui.drawText(titlePos, "MUSIC", Color.WHITE, Color.BLACK);
        gui.drawText(barPos, text, Color.WHITE, Color.BLACK);
    }
}
