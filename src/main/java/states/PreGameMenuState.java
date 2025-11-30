package states;

import gui.GUI;
import viewer.menu.PreGameMenuViewer;

import java.io.IOException;

public class PreGameMenuState implements GameState {
    private final PreGameMenuViewer viewer;

    public PreGameMenuState(GUI gui) {
        this.viewer = new PreGameMenuViewer(gui);
    }

    @Override
    public void menu() throws IOException {
        viewer.draw();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {}

}
