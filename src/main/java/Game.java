import gui.GUI;
import model.Position;
import viewer.Color;

import java.awt.*;
import java.io.IOException;

public class Game {
    private final GUI gui;
    private boolean running = true;

    public Game(GUI gui) {
        this.gui = gui;
    }

    private void draw() throws IOException {
        gui.clear();

        gui.drawText(new Position(1, 1), "Hello World", Color.WHITE);


        gui.refresh();
    }

    public void run() throws IOException {
        while (running) {
            draw();

            GUI.ACTION action = gui.getNextAction();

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
