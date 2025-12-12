package viewer.menu;

import gui.GUI;
import model.Position;
import viewer.Color;

import java.io.IOException;

public class OptionsMenuViewer {
    private final GUI gui;

    public OptionsMenuViewer(GUI gui) {
        this.gui = gui;
    }

    public void draw() throws IOException {
        gui.clear();
        gui.drawText(new Position(42,5), "OPTIONS", Color.WHITE, Color.BLACK);
        //gui.drawText(new Position(42,20), "CHANGE LEVEL", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(42,23), "MUSIC", Color.WHITE, Color.BLACK);
        gui.refresh();
    }
}
