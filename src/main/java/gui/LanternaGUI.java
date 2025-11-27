package gui;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFrame;
import model.Position;
import viewer.Color;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;

public class LanternaGUI implements GUI {
    private final Screen screen;
    private final TextGraphics graphics;
    private final int width;
    private final int height;

    public LanternaGUI(int width, int height) throws IOException, URISyntaxException, FontFormatException {

        Screen scr = createScreen(width, height);
        this.screen = scr;
        this.graphics = scr.newTextGraphics();

        TerminalSize size = scr.getTerminalSize();
        this.width = size.getColumns();
        this.height = size.getRows();
    }

    private Screen createScreen(int width, int height)
            throws IOException, URISyntaxException, FontFormatException {

        AWTTerminalFontConfiguration fontConfig = loadSquareFont();

        DefaultTerminalFactory factory = new DefaultTerminalFactory()
                .setInitialTerminalSize(new TerminalSize(width, height))
                .setTerminalEmulatorFontConfiguration(fontConfig)
                .setForceAWTOverSwing(true)
                .setTerminalEmulatorTitle("X DEFENSE");

        Terminal terminal = factory.createTerminal();

        Screen scr = new TerminalScreen(terminal);
        scr.setCursorPosition(null);
        scr.startScreen();
        scr.doResizeIfNecessary();

        return scr;
    }

    private AWTTerminalFontConfiguration loadSquareFont()
            throws URISyntaxException, IOException, FontFormatException {

        URL resource = getClass().getClassLoader().getResource("fonts/square.ttf");
        if (resource == null) {
            throw new IllegalStateException("Resource fonts/square.ttf not found");
        }

        File fontFile = new File(resource.toURI());
        Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(font);

        Font newFont = font.deriveFont(Font.PLAIN, 18f);

        return AWTTerminalFontConfiguration.newInstance(newFont);
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() {
        try {
            screen.refresh();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public void drawChar(Position position, char c, Color color) {
        graphics.setForegroundColor(color.toTextColor());
        graphics.putString(position.getX(), position.getY(), String.valueOf(c));
    }

    @Override
    public void drawText(Position position, String text, Color color) {
        graphics.setForegroundColor(color.toTextColor());
        graphics.putString(position.getX(), position.getY(), text);
    }

    @Override
    public void drawRectangle(Position position, int width, int height, Color color) {
        graphics.setForegroundColor(color.toTextColor());
        graphics.fillRectangle(
                new TerminalPosition(position.getX(), position.getY()),
                new TerminalSize(width, height),
                ' '
        );
    }

    @Override
    public ACTION getNextAction() throws IOException {
        KeyStroke key = screen.readInput();
        if (key == null) return ACTION.QUIT;

        KeyType type = key.getKeyType();
        Character c = key.getCharacter();

        switch (type) {
            case Escape:
                return ACTION.PAUSE;
            case EOF:
                return ACTION.QUIT;
            default:
                break;
        }


        if (c != null) {
            switch (Character.toLowerCase(c)) {
                case 'q':
                    return ACTION.QUIT;
                default:
                    break;
            }
        }

        return ACTION.NONE;
    }
}
