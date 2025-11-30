package viewer.menu;

import gui.GUI;
import model.Position;
import viewer.Color;

import java.io.IOException;

public class GameOverMenuViewer {
    private final GUI gui;

    public GameOverMenuViewer(GUI gui) {
        this.gui = gui;
    }

    public void draw() throws IOException {
        gui.clear();
        gui.drawText(new Position(40,5), "GAME OVER", Color.RED, Color.BLACK);
        gui.drawText(new Position(40,20), "TRY AGAIN", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(40,23), "QUIT", Color.WHITE, Color.BLACK);
        gui.refresh();
    }
}
