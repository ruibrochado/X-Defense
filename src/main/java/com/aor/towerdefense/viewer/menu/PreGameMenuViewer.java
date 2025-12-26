package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;

import java.io.IOException;

public class PreGameMenuViewer {
    private final GUI gui;

    public PreGameMenuViewer(GUI gui) {
        this.gui = gui;
    }

    public void draw() throws IOException {
        //main goal
        gui.drawText(new Position(10, 5), "MAIN GOAL", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11, 7), "survive successive waves per level across easy, medium, and hard by stopping", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11, 8), "enemies from reaching the end of the path", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11, 10), "use your starting resources to place towers then upgrade strategically as ", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11, 11), "waves get harder", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11, 13), "spend your coins wisely to build a defense that can handle every wave", Color.WHITE, Color.BLACK);

        //essential keys
        gui.drawText(new Position(10, 17), "CONTROLS", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11, 19), "mouse - click to preview a towers range. click again on the same tile", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11, 20), "to place it; click start to begin the wave and click in upgrade buttons to", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11, 21), "improve the selected tower", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11, 23), "esc - pause the game", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11, 25), "pause menu - open options to adjust the volume", Color.WHITE, Color.BLACK);
        gui.drawText(new Position(11, 27), "x - cancel tower", Color.WHITE, Color.BLACK);
    }
}
