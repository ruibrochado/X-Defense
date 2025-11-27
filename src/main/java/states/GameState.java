package states;

import gui.GUI;

import java.io.IOException;

public interface GameState {
    void mainMenu() throws IOException;
    void keyPressed(GUI.ACTION action);
}
