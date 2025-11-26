import viewer.FontLoader;
import viewer.TextOutput;

import java.awt.*;
import java.io.IOException;

public class Application {
    public static void main(String[] args) throws Exception {
        Font font = new FontLoader().loadFont("square.ttf");
        Game game = new Game(font);
        game.run();
    }
}
