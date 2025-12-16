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
        gui.drawText(new Position(10,7), "Stop all enemy waves from reaching the end of the path by strategically", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(10,8), "placing and upgrading towers. Manage your coins wisely to prepare for", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(10,9), "incoming enemy waves", Color.WHITE, Color.BLACK);
        //essential keys
        gui.drawText(new Position(10,12), "CONTROLS", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(10,14), "Mouse - Hover to preview a tower’s range. Click to place", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(10,15), "ESC - Pause the game", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(10,16), "Pause Menu - Open Options to adjust the volume", Color.WHITE, Color.BLACK);
        //gui.refresh();
    }
}
