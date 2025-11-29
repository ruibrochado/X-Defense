package states;

import gui.GUI;
import viewer.menu.PauseMenuViewer;

import java.io.IOException;

public class PauseMenuState implements GameState {
    private final PauseMenuViewer viewer;

    public PauseMenuState(GUI gui) {
        this.viewer = new PauseMenuViewer(gui);
    }

    @Override
    public void menu() throws IOException {
        viewer.draw();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {}
}
