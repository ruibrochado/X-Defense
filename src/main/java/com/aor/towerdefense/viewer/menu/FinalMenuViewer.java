package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.game.SpriteViewer;

import java.io.IOException;

public class FinalMenuViewer {
    private final Position origin;
    private MenuImages currentMenu;
    private SpriteViewer spriteViewer;

    public FinalMenuViewer(MenuImages finalMenu, Position origin) throws IOException {
        this.origin = origin;
        setMenu(finalMenu);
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
}
