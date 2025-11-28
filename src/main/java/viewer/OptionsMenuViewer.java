package viewer;

import gui.GUI;
import model.Position;

import java.io.IOException;

public class OptionsMenuViewer {
    private final GUI gui;

    public OptionsMenuViewer(GUI gui) {
        this.gui = gui;
    }

    public void draw() throws IOException {
        gui.clear();
        gui.drawText(new Position(40,20), "OPTIONS MENU", Color.WHITE);
        gui.refresh();
    }
}
