import gui.GUI;
import gui.LanternaGUI;
import states.GameState;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Application {
    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        System.setProperty("awt.toolkit", "sun.awt.X11.XToolkit");
        GUI gui = new LanternaGUI(70, 35);
        Game game = new Game(gui);
        game.run();
    }
}
