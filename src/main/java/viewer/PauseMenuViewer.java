package viewer;

import gui.GUI;
import model.Position;

import java.io.IOException;

public class PauseMenuViewer {
    private final GUI gui;

    public PauseMenuViewer(GUI gui) {
        this.gui = gui;
    }

    public void draw() throws IOException {
        gui.clear();
        gui.drawText(new Position(40,20), "PAUSE MENU", Color.WHITE);
        gui.refresh();
    }
}
