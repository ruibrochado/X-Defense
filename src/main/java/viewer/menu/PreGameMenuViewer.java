package viewer.menu;

import gui.GUI;
import model.Position;
import viewer.Color;

import java.io.IOException;

public class PreGameMenuViewer {
    private final GUI gui;

    public PreGameMenuViewer(GUI gui) {
        this.gui = gui;
    }

    public void draw() throws IOException {
        gui.clear();
        gui.drawText(new Position(10,5), "ESSENTIAL KEYS:", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(10,15), "MAIN GOAL:", Color.WHITE, Color.BLACK);
        gui.refresh();
    }
}
