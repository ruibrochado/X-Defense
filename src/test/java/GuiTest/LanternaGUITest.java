import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.gui.LanternaGUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class LanternaGUITest {

    private Screen screen;
    private TextGraphics graphics;
    private LanternaGUI gui;

    @BeforeEach
    public void setUp() {
        screen = mock(Screen.class);
        graphics = mock(TextGraphics.class);
        gui = new LanternaGUI(screen, graphics, 80, 25);
    }

    @Test
    public void getWidthAndHeightTest() {
        LanternaGUI gui = new LanternaGUI(screen, graphics, 100, 50);

        assertEquals(100, gui.getWidth());
        assertEquals(50, gui.getHeight());
    }

    @Test
    public void clearTest() {
        gui.clear();
        verify(screen).clear();
    }

    @Test
    public void refreshTest() throws IOException {
        gui.refresh();
        verify(screen).doResizeIfNecessary();
        verify(screen).refresh();
    }

    @Test
    public void closeTest() throws IOException {
        gui.close();
        verify(screen).close();
    }

    @Test
    public void drawCharTest() {
        Position position = new Position(75, 15);
        gui.drawChar(position, 'X', Color.RED);

        verify(graphics).setForegroundColor(Color.RED.toTextColor());
        verify(graphics).putString(75, 15, "X");
    }

    @Test
    public void drawTextTest() {
        Position pos = new Position(10, 5);
        gui.drawText(pos, "TEST", Color.RED, Color.BLACK);

        verify(graphics).setBackgroundColor(Color.BLACK.toTextColor());
        verify(graphics).setForegroundColor(Color.RED.toTextColor());
        verify(graphics).putString(10, 5, "TEST");
    }

    @Test
    public void drawRectangleTest() {
        Position pos = new Position(20, 10);
        gui.drawRectangle(pos, 4, 2, Color.BLUE);

        verify(graphics).setBackgroundColor(Color.BLUE.toTextColor());
        verify(graphics).fillRectangle(any(), any(), eq(' '));
    }

    @Test
    public void drawPixelSetsCharacterWithGivenRgbColor() {
        Position pos = new Position(9, 13);

        gui.drawPixel(pos, 10, 20, 30);

        verify(graphics).setCharacter(eq(9), eq(13), any(TextCharacter.class));
    }

    @Test
    public void getNextActionTest() throws IOException {
        KeyStroke escape = mock(KeyStroke.class);
        when(escape.getKeyType()).thenReturn(KeyType.Escape);
        when(escape.getCharacter()).thenReturn(null);

        KeyStroke eof = mock(KeyStroke.class);
        when(eof.getKeyType()).thenReturn(KeyType.EOF);
        when(eof.getCharacter()).thenReturn(null);

        KeyStroke qKey = mock(KeyStroke.class);
        when(qKey.getKeyType()).thenReturn(KeyType.Character);
        when(qKey.getCharacter()).thenReturn('q');

        KeyStroke oneKey = mock(KeyStroke.class);
        when(oneKey.getKeyType()).thenReturn(KeyType.Character);
        when(oneKey.getCharacter()).thenReturn('1');

        KeyStroke xKey = mock(KeyStroke.class);
        when(xKey.getKeyType()).thenReturn(KeyType.Character);
        when(xKey.getCharacter()).thenReturn('x');

        when(screen.pollInput())
                .thenReturn(escape)  // PAUSE
                .thenReturn(eof)     // NONE (no mapping in your code)
                .thenReturn(qKey)    // NONE
                .thenReturn(oneKey)  // NONE
                .thenReturn(xKey)    // CANCEL_TOWER
                .thenReturn(null);   // NONE

        assertEquals(GUI.ACTION.PAUSE, gui.getNextAction());
        assertEquals(GUI.ACTION.NONE, gui.getNextAction());
        assertEquals(GUI.ACTION.NONE, gui.getNextAction());
        assertEquals(GUI.ACTION.NONE, gui.getNextAction());
        assertEquals(GUI.ACTION.CANCEL_TOWER, gui.getNextAction());
        assertEquals(GUI.ACTION.NONE, gui.getNextAction());

        verify(screen, times(6)).pollInput();
    }
}
