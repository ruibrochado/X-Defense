package viewer.menu;

import gui.GUI;
import model.Position;
import viewer.Color;

import java.io.IOException;

public class ChooseMapMenuViewer {
    private final GUI gui;

    public ChooseMapMenuViewer(GUI gui) {
        this.gui = gui;
    }

    public void draw() throws IOException {
        //gui.clear();
        gui.drawText(new Position(41,5), "CHOOSE MAP:", Color.WHITE, Color.BLACK);
        //gui.refresh();
    }
}
