package states;

import gui.GUI;
import model.map.MapNumber;
import viewer.menu.MainMenuViewer;

import java.io.IOException;

public class MainMenuState implements GameState {
    private final MainMenuViewer viewer;
    private GUI gui;

    public MainMenuState(GUI gui) {
        this.gui = gui;
        this.viewer = new MainMenuViewer(gui);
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
            case PREGAME-> gameManager.changeState(new PreGameMenuState(gui));
            case GAMEOVER -> gameManager.changeState(new GameOverMenuState(gui));
            default -> {
            }
        }
    }
}
