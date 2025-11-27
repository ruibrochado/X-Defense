package viewer;

import gui.GUI;
import model.Position;
import viewer.Color;

import java.io.IOException;

public class MainMenuViewer {
    private final GUI gui;

    public MainMenuViewer(GUI gui) {
            this.gui = gui;
        }

    public void draw() throws IOException {
        gui.clear();
        gui.drawText(new Position(50,10), "MAIN MENU", Color.WHITE);
        gui.refresh();
    }
}

