package states;

import gui.GUI;
import viewer.MainMenuViewer;
import viewer.Color;

import java.io.IOException;

public class MainMenuState implements GameState {
    private final MainMenuViewer viewer;

    public MainMenuState(GUI gui) {
        this.viewer = new MainMenuViewer(gui);
    }

    @Override
    public void mainMenu() throws IOException {
        viewer.draw();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {}
}
