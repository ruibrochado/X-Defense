package states;

import gui.GUI;
import model.Music;

import java.io.IOException;

public interface GameState {
    void menu() throws IOException;
    void keyPressed(GUI.ACTION action);
}
