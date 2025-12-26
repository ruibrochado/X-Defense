import audio.AudioManager;
import audio.AudioService;
import gui.GUI;
import gui.LanternaGUI;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Application {
    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        GUI gui = new LanternaGUI(90, 35);
        AudioService audio = new AudioManager();
        Game game = new Game(gui, audio);
        game.run();
    }
}
