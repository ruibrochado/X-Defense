import gui.GUI;
import model.Position;
import states.*;
import model.map.MapNumber;
import viewer.game.MapViewer;

import java.io.IOException;

public class Game {
    private final GUI gui;
    //private final MapViewer mapviewer;

    public Game(GUI gui) throws IOException {
        this.gui = gui;
        //this.mapviewer = new MapViewer(MapNumber.MAP1, new Position(0, 0));

        GameManager.get().init(gui);
    }

    public void run() throws IOException {
        GameManager gamemanager = GameManager.get();

        while (gamemanager.isRunning()) {
            GameState state = gamemanager.getState();

            state.menu();
            GUI.ACTION action = gui.getNextAction();
            state.keyPressed(action);

            gui.refresh();
        }
        gui.close();
    }
}