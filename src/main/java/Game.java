import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import viewer.TextOutput;

import java.awt.*;
import java.io.IOException;

public class Game {
    private Screen screen;
    private TextOutput output;

    public Game(Font newfont) throws Exception {
        AWTTerminalFontConfiguration cfg = AWTTerminalFontConfiguration.newInstance(newfont);
        //TerminalSize terminalSize = new TerminalSize(40, 20);
        Terminal terminal = new DefaultTerminalFactory()
                .setInitialTerminalSize(new TerminalSize(154, 40)) //estava weight, height
                .setTerminalEmulatorFontConfiguration(cfg)
                .setForceAWTOverSwing(true)
                .createTerminal();

        //Terminal terminal = terminalFactory.createTerminal();
        screen = new TerminalScreen(terminal);

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

        output = new TextOutput(screen);
    }

    private void draw() throws IOException {
        screen.clear();

        TextGraphics graphics = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();
        graphics.setBackgroundColor(TextColor.Factory.fromString("#000000"));
        graphics.fillRectangle(new TerminalPosition(0, 0), size, ' ');
        output.write(5,5,"Hello World");

        screen.refresh();
    }

    public void run() throws IOException {
        while (true) {
            draw();
            KeyStroke key = screen.readInput();
            if (key.getCharacter()!= null && key.getCharacter().equals('q')) {
                screen.stopScreen();
                System.exit(0);
            }
            else if (key.getKeyType() == KeyType.EOF){
                break;
            }
        }
    }
}
