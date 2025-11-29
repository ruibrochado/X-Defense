package viewer.menu;

import gui.GUI;
import model.Position;
import viewer.Color;

import java.io.IOException;

public class PauseMenuViewer {
    private final GUI gui;

    public PauseMenuViewer(GUI gui) {
        this.gui = gui;
    }

    public void draw() throws IOException {
        gui.clear();
        gui.drawText(new Position(40,5), "PAUSE MENU", Color.WHITE, Color.BLACK);
        gui.refresh();
    }
}
