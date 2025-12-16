package states;

import gui.GUI;

import java.io.IOException;

public interface GameState {
    void menu() throws IOException;
    void keyPressed(GUI.ACTION action);
    void step(long time);
}
