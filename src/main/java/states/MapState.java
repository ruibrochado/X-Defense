package states;

import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.game.MapViewer;

import java.io.IOException;

public class MapState implements GameState {
    private final GUI gui;
    private final MapViewer mapviewer;

    public MapState(GUI gui, MapViewer mapviewer) {
        this.gui = gui;
        this.mapviewer = mapviewer;
    }

    @Override
    public void mainMenu() throws IOException {
        gui.clear();
        mapviewer.draw(gui);
        gui.drawText(new Position(75, 1), "Hello World", Color.RED);
        gui.refresh();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        switch (action) {
            case MAP1 -> setMapSafe(MapNumber.MAP1);
            case MAP2 -> setMapSafe(MapNumber.MAP2);
            case MAP3 -> setMapSafe(MapNumber.MAP3);
        }
    }


    private void setMapSafe(MapNumber n) {
        try {
            mapviewer.setMap(n);
        } catch (IOException e) {
        }
    }
}
