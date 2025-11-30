package states;

import gui.GUI;
import viewer.menu.GameOverMenuViewer;

import java.io.IOException;

public class GameOverMenuState implements GameState {
    private final GameOverMenuViewer viewer;

    public GameOverMenuState(GUI gui) {
        this.viewer = new GameOverMenuViewer(gui);
    }

    @Override
    public void menu() throws IOException {
        viewer.draw();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {}
}
