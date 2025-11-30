import gui.GUI;
import model.Position;
import model.Tower;
import states.*;
import model.map.MapNumber;
import viewer.Color;
import viewer.game.MapViewer;
import viewer.game.TowerViewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Game {
    private final GUI gui;
    private GameState state;
    private boolean running = true;
    private final MapViewer mapviewer;

    public Game(GUI gui) throws IOException {
        this.gui = gui;
        this.state = new MainMenuState(gui);
        this.mapviewer = new MapViewer(MapNumber.MAP1, new Position(0, 0));
    }

    /* posto no MapState.java
     private void draw() throws IOException {
        gui.clear();

        mapviewer.draw(gui);
        gui.drawText(new Position(75, 1), "Hello World", Color.RED);


        gui.refresh();
    }
    */

    public void run() throws IOException {
        while (running) {
            state.menu();
            GUI.ACTION action = gui.getNextAction();
            state.keyPressed(action);

            //draw();
            //GUI.ACTION action = gui.getNextAction();

            switch (action) {
                case QUIT -> running = false;
                case PLAY -> state = new MapState(gui, mapviewer);
                case PAUSE  -> state = new PauseMenuState(gui);
                case OPTIONS -> state = new OptionsMenuState(gui);
                case GAMEOVER -> state = new GameOverMenuState(gui);
                case PREGAME-> state = new PreGameMenuState(gui);
                default -> {
                }
            }
            gui.refresh();
        }
        gui.close();
    }

    /* posto no MapState.java
    private void setMapSafe(MapNumber n) {
        try {
            mapviewer.setMap(n);
        } catch (IOException e) {
        }
    }

    private void menuMap() throws IOException {
        gui.clear();
        draw();
    }
    */
}
