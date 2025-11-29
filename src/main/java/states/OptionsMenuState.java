package states;

import gui.GUI;
import viewer.menu.OptionsMenuViewer;

import java.io.IOException;

public class OptionsMenuState implements GameState {
    private final OptionsMenuViewer viewer;

    public OptionsMenuState(GUI gui) {
        this.viewer = new OptionsMenuViewer(gui);
    }

    @Override
    public void menu() throws IOException {
        viewer.draw();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {}
}