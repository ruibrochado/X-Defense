package gui;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import model.Position;
import viewer.Color;

import java.io.IOException;

public class LanternaGUI implements GUI {
    private final Screen screen;
    private final TextGraphics graphics;
    private final int width;
    private final int height;

    public LanternaGUI(int width, int height) throws IOException {
        // cria terminal com tamanho inicial pedido
        DefaultTerminalFactory factory = new DefaultTerminalFactory()
                .setInitialTerminalSize(new TerminalSize(width, height));

        Terminal terminal = factory.createTerminal();
        Screen scr = new TerminalScreen(terminal);

        scr.setCursorPosition(null);
        scr.startScreen();
        scr.doResizeIfNecessary();

        this.screen = scr;
        this.graphics = scr.newTextGraphics();

        // usa o tamanho real do terminal
        TerminalSize size = scr.getTerminalSize();
        this.width = size.getColumns();
        this.height = size.getRows();
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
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
}

