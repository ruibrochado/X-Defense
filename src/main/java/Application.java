import gui.GUI;
import gui.LanternaGUI;
import states.GameState;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Application {
    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        GUI gui = new LanternaGUI(90, 35);
        Game game = new Game(gui);
        game.run();
    }
}
