import gui.GUI;
import model.Position;
import states.*;
import model.map.MapNumber;
import viewer.game.MapViewer;

import java.io.IOException;

public class Game {
    private final GUI gui;
    //private GameState state;
    //private boolean running = true;
    private final MapViewer mapviewer;

    public Game(GUI gui) throws IOException {
        this.gui = gui;
        //this.state = new MainMenuState(gui);
        this.mapviewer = new MapViewer(MapNumber.MAP1, new Position(0, 0));
        GameManager.get().init(gui);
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
        GameManager gamemanager = GameManager.get();

        while (gamemanager.isRunning()) {
            GameState state = gamemanager.getState();

            state.menu();
            GUI.ACTION action = gui.getNextAction();
            state.keyPressed(action);

            //draw();
            //GUI.ACTION action = gui.getNextAction();

            /*
            switch (action) {
                case QUIT -> gameManager.stop();
                case PLAY -> gameManager.startMap(MapNumber.MAP1);
                case PAUSE  -> gameManager.changeState(new PauseMenuState(gui));
                case OPTIONS -> gameManager.changeState(new OptionsMenuState(gui));
                case PREGAME-> gameManager.changeState(new PreGameMenuState(gui));
                case GAMEOVER -> gameManager.changeState(new GameOverMenuState(gui));
                default -> {
                }

             */
            gui.refresh();
        }
        gui.close();
    }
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
