package states;

import gui.GUI;
import model.Position;
import model.Tower;
import model.map.MapNumber;
import viewer.Color;
import viewer.game.MapViewer;
import viewer.game.TowerViewer;

import java.io.IOException;

public class MapState implements GameState {
    private final GUI gui;
    private final MapViewer mapviewer;
    private final TowerViewer towerViewer;
    private final Tower testTower;

    public MapState(GUI gui, MapViewer mapviewer) {
        this.gui = gui;
        this.mapviewer = mapviewer;
        this.towerViewer = new TowerViewer();
        this.testTower = new Tower(5,5);
    }

    @Override
    public void menu() throws IOException {
        gui.clear();
        mapviewer.draw(gui);
        gui.drawText(new Position(75, 1), "Q quit", Color.RED, Color.BLACK);
        gui.drawText(new Position(75, 3), "1,2,3 change map", Color.RED, Color.BLACK);
        gui.drawText(new Position(75, 5), "P play menu", Color.RED, Color.BLACK);
        gui.drawText(new Position(75, 7), "O options menu", Color.RED, Color.BLACK);
        gui.drawText(new Position(75, 9), "ESC pause game", Color.RED, Color.BLACK);
        towerViewer.draw(gui,testTower);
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
