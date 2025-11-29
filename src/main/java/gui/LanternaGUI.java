package gui;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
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
import viewer.FontLoader;

import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;
import java.net.URISyntaxException;
import com.googlecode.lanterna.graphics.TextGraphics;

public class LanternaGUI implements GUI {
    private final Screen screen;
    private Terminal terminal;
    private final TextGraphics graphics;
    private final int width;
    private final int height;
    private MouseClickListener mouseClickListener;

    public LanternaGUI(int width, int height) throws IOException, URISyntaxException, FontFormatException {
        Terminal ter = createTerminal(width,height);
        this.terminal = ter;
        Screen scr = createScreen(terminal);
        this.screen = scr;
        this.graphics = scr.newTextGraphics();

        TerminalSize size = scr.getTerminalSize();
        this.width = size.getColumns();
        this.height = size.getRows();
        setupMouseListener();
    }

    private void setupMouseListener() {
        if (terminal instanceof AWTTerminalFrame) {
            AWTTerminalFrame awtTerminal = (AWTTerminalFrame) terminal;
            java.awt.Component component = awtTerminal.getComponent(0);

            component.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    int cellWidth = component.getWidth() / awtTerminal.getTerminalSize().getColumns();
                    int cellHeight = component.getHeight() / awtTerminal.getTerminalSize().getRows();

                    int cellX = e.getX() / cellWidth;
                    int cellY = e.getY() / cellHeight;
                    Position clickPos = new Position(cellX, cellY);

                    if (e.getButton() == java.awt.event.MouseEvent.BUTTON1) {
                        if (mouseClickListener != null) {
                            mouseClickListener.onMouseClick(clickPos);
                        }
                    }
                }
            });
        }
    }

    @Override
    public void setMouseClickListener(MouseClickListener listener) {
        this.mouseClickListener = listener;
    }

    @Override
    public void drawButton(Position position, String text, boolean isActive) {
        int buttonWidth = text.length() + 2;

        Color bgColor, textColor;
        if (isActive) {
            bgColor = Color.GREEN;
            textColor = Color.WHITE;
        } else {
            bgColor = Color.WHITE;
            textColor = Color.BLACK;
        }

        drawRectangle(position, buttonWidth, 1, bgColor);
        drawText(new Position(position.getX() + 1, position.getY()), text, textColor, bgColor);
    }

    private Terminal createTerminal(int width, int height)
            throws IOException, URISyntaxException, FontFormatException {

        AWTTerminalFontConfiguration fontConfig = loadSquareFont();

        DefaultTerminalFactory factory = new DefaultTerminalFactory()
                .setInitialTerminalSize(new TerminalSize(width, height))
                .setTerminalEmulatorFontConfiguration(fontConfig)
                .setForceAWTOverSwing(true)
                .setTerminalEmulatorTitle("X DEFENSE");

        return factory.createTerminal();
    }

    //For Tests
    public LanternaGUI(Screen screen, TextGraphics graphics, int width, int height) {
        this.screen = screen;
        this.graphics = graphics;
        this.width = width;
        this.height = height;
    }

    private Screen createScreen(Terminal terminal) throws IOException {
            Screen scr = new TerminalScreen(terminal);
            scr.setCursorPosition(null);
            scr.startScreen();
            scr.doResizeIfNecessary();

    private Screen createScreen(int width, int height) throws IOException, URISyntaxException, FontFormatException {

        AWTTerminalFontConfiguration fontConfig = loadSquareFont();

        DefaultTerminalFactory factory = new DefaultTerminalFactory()
                .setInitialTerminalSize(new TerminalSize(width, height))
                .setTerminalEmulatorFontConfiguration(fontConfig)
                .setForceAWTOverSwing(true)
                .setTerminalEmulatorTitle("X DEFENSE");

        Terminal terminal = factory.createTerminal();
        //Mouse implementation
        if (terminal instanceof AWTTerminalFrame) {
            AWTTerminalFrame awtTerminal = (AWTTerminalFrame) terminal;
            java.awt.Component component = awtTerminal.getComponent(0);

            component.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    TerminalSize terminalSize = awtTerminal.getTerminalSize();
                    java.awt.Dimension componentSize = component.getSize();

                    int cellSize = componentSize.width / terminalSize.getColumns();
                    int cellX = e.getX() / cellSize;
                    int cellY = e.getY() / cellSize;

                    if (e.getButton() == java.awt.event.MouseEvent.BUTTON1) {
                        System.out.println("Left click at cell: " + cellX + ", " + cellY);
                    }
                }
            });
        }
        //Mouse implementation end
        Screen scr = new TerminalScreen(terminal);
        scr.setCursorPosition(null);
        scr.startScreen();
        scr.doResizeIfNecessary();

        return scr;
    }

    private AWTTerminalFontConfiguration loadSquareFont() throws URISyntaxException, IOException, FontFormatException {

        FontLoader loader = new FontLoader();
        Font baseFont = loader.loadFont("square.ttf");

        public void drawText(Position position, String text, Color textcolor, Color backgroundcolor) {
            graphics.setBackgroundColor(backgroundcolor.toTextColor());
            graphics.setForegroundColor(textcolor.toTextColor());
            graphics.putString(position.getX(), position.getY(), text);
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
    public void drawText(Position position, String text, Color textcolor, Color backgroundcolor) {
        graphics.setBackgroundColor(backgroundcolor.toTextColor());
        graphics.setForegroundColor(textcolor.toTextColor());
        graphics.putString(position.getX(), position.getY(), text);
    }

    @Override
    public void drawRectangle(Position position, int width, int height, Color color) {
        graphics.setBackgroundColor(color.toTextColor());
        graphics.fillRectangle(
                new TerminalPosition(position.getX(), position.getY()),
                new TerminalSize(width, height),
                ' '
        );
    }

    @Override
    public void drawPixel(Position position, int r, int g, int b) {
        TextColor.RGB color = new TextColor.RGB(r, g, b);
        TextCharacter ch = new TextCharacter(' ', color, color);
        graphics.setCharacter(position.getX(), position.getY(), ch);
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
                case 'p':
                    return ACTION.PLAY;
                case 'o':
                    return ACTION.OPTIONS;
                case '1':
                    return ACTION.MAP1;
                case '2':
                    return ACTION.MAP2;
                case '3':
                    return ACTION.MAP3;
                default:
                    break;
            }
        }

        return ACTION.NONE;
    }

}
