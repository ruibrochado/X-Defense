package states;

import gui.GUI;
import model.map.MapNumber;
import viewer.menu.LevelWonMenuViewer;

import java.io.IOException;

public class LevelWonMenuState implements GameState {
    private final LevelWonMenuViewer viewer;
    private GUI gui;

    public LevelWonMenuState(GUI gui) {
        this.gui = gui;
        this.viewer = new LevelWonMenuViewer(gui);
    }

    @Override
    public void menu() throws IOException {
        viewer.draw();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        GameManager gameManager = GameManager.get();

        //temporary implementation
        switch (action) {
            case QUIT -> gameManager.stop();
            case PLAY -> gameManager.startMap(MapNumber.MAP1);
            case PAUSE  -> gameManager.changeState(new PauseMenuState(gui));
            case OPTIONS -> gameManager.changeState(new OptionsMenuState(gui));
            case WON -> gameManager.changeState(new OptionsMenuState(gui));
            case PREGAME-> gameManager.changeState(new PreGameMenuState(gui));
            case GAMEOVER -> gameManager.changeState(new GameOverMenuState(gui));
            default -> {
            }
        }
    }
}
