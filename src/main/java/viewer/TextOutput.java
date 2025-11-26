package viewer;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFrame;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.io.File;
import java.net.URL;

public class TextOutput {
    private Screen screen;
    private TextGraphics graphics;

    public TextOutput(Screen screen) {
        this.screen = screen;
        this.graphics = screen.newTextGraphics();
    }

    public void write(int x, int y, String text) {
        graphics.putString(x, y, text);
    }
}
