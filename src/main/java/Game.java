import gui.GUI;
import model.Position;
import states.GameState;
import states.MainMenuState;
import viewer.Color;

import java.io.IOException;

public class Game {
    private final GUI gui;
    private GameState state;
    private boolean running = true;

    public Game(GUI gui) {
        this.gui = gui;
        this.state = new MainMenuState(gui);
    }

    private void draw() throws IOException {
        gui.clear();

        gui.drawText(new Position(1, 1), "Hello World", Color.WHITE);

        gui.refresh();
    }

    public void run() throws IOException {
        while (running) {
            state.mainMenu();
            GUI.ACTION action = gui.getNextAction();
            state.keyPressed(action);

            //draw();
            //GUI.ACTION action = gui.getNextAction();

            switch (action) {
                case QUIT -> running = false;
                case PAUSE  -> {

                }
                default -> {

                }
            }
        }
        gui.close();
    }
}
