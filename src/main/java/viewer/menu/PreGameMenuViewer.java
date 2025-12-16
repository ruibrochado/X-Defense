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
        //gui.clear();
        //main goal
        gui.drawText(new Position(10,5), "MAIN GOAL", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11,7), "stop all enemy waves from reaching the end of the path by strategically", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11,8), "placing and upgrading towers. manage your coins wisely to prepare for", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11,9), "incoming enemy waves", Color.WHITE, Color.BLACK);
        //essential keys
        gui.drawText(new Position(10,12), "CONTROLS", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11,14), "mouse - click to preview a towers range. click again on the same tile", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11,15), "to place it", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11,17), "esc - pause the game", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11,19), "pause menu - open options to adjust the volume", Color.WHITE, Color.BLACK);
        //gui.refresh();
    }
}
