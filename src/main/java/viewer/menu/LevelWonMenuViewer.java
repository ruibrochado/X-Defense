package viewer.menu;

import gui.GUI;
import model.Position;
import viewer.game.SpriteViewer;

import java.io.IOException;

public class LevelWonMenuViewer {
    private final Position origin;
    private MenuImages currentMenu;
    private SpriteViewer spriteViewer;

    public LevelWonMenuViewer(MenuImages levelwonMenu, Position origin) throws IOException {
        this.origin = origin;
        setMenu(levelwonMenu);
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
