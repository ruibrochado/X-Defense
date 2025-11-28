import gui.GUI;
import model.Position;
import states.GameState;
import states.MainMenuState;
import model.map.MapNumber;
import states.MapState;
import states.PauseMenuState;
import viewer.Color;
import viewer.game.MapViewer;

import java.io.IOException;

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

                default -> {

                }
            }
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
