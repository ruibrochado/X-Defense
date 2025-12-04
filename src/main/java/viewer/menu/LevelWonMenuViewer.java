package viewer.menu;

import gui.GUI;
import model.Position;
import viewer.Color;

import java.io.IOException;

public class LevelWonMenuViewer {
    private final GUI gui;

    public LevelWonMenuViewer(GUI gui) {
        this.gui = gui;
    }

    public void draw() throws IOException {
        gui.clear();
        gui.drawText(new Position(40,5), "You've won! Congrats :)", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(40,20), "Next level", Color.WHITE, Color.BLACK);
        gui.refresh();
    }
}
