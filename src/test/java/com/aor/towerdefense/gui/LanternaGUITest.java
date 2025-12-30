package com.aor.towerdefense.gui;

import com.aor.towerdefense.gui.input.MouseClickListener;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFrame;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class LanternaGUITest {

    private Screen screen;
    private TextGraphics graphics;
    private LanternaGUI gui;

    private static void setField(Object target, String name, Object value) {
        try {
            Field f = target.getClass().getDeclaredField(name);
            f.setAccessible(true);
            f.set(target, value);
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

    private static void invokeSetupMouseListener(LanternaGUI gui) {
        try {
            Method m = LanternaGUI.class.getDeclaredMethod("setupMouseListener");
            m.setAccessible(true);
            m.invoke(gui);
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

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
                .thenReturn(eof)     // NONE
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

    @Test
    public void drawChar_setsBackgroundColorWhenBackCharacterExists() throws Exception {
        Position position = new Position(75, 15);

        TextColor bg = new TextColor.RGB(1, 2, 3);
        TextCharacter back = new TextCharacter(' ', TextColor.ANSI.WHITE, bg);

        when(screen.getBackCharacter(eq(new TerminalPosition(75, 15)))).thenReturn(back);

        gui.drawChar(position, 'X', Color.RED);

        verify(graphics).setBackgroundColor(eq(bg));
        verify(graphics).setForegroundColor(Color.RED.toTextColor());
        verify(graphics).putString(75, 15, "X");
    }

    @Test
    public void drawChar_doesNotSetBackgroundColorWhenBackCharacterIsNull() throws Exception {
        Position position = new Position(75, 15);

        when(screen.getBackCharacter(eq(new TerminalPosition(75, 15)))).thenReturn(null);

        gui.drawChar(position, 'X', Color.RED);

        verify(graphics, never()).setBackgroundColor(any(TextColor.class));
        verify(graphics).setForegroundColor(Color.RED.toTextColor());
        verify(graphics).putString(75, 15, "X");
    }

    @Test
    public void drawButton_drawsRectangleAndTextWithPadding() throws IOException {
        Position pos = new Position(20, 10);

        gui.drawButton(pos, "OK", false, Color.WHITE, Color.BLACK);

        verify(graphics).fillRectangle(
                eq(new TerminalPosition(20, 10)),
                eq(new TerminalSize(4, 1)),
                eq(' ')
        );

        verify(graphics).putString(21, 10, "OK");
    }

    @Test
    void mouseClickIsTranslatedToCellCoordinatesAndDelegated() {
        Screen screen = mock(Screen.class);
        TextGraphics graphics = mock(TextGraphics.class);

        LanternaGUI gui = new LanternaGUI(screen, graphics, 80, 25);

        AWTTerminalFrame terminal = mock(AWTTerminalFrame.class);
        Component component = mock(Component.class);

        when(terminal.getComponent(0)).thenReturn(component);
        when(terminal.getTerminalSize()).thenReturn(new TerminalSize(10, 5));

        when(component.getWidth()).thenReturn(100);
        when(component.getHeight()).thenReturn(50);

        when(component.getLocationOnScreen()).thenReturn(new Point(0, 0));

        MouseClickListener listener = mock(MouseClickListener.class);
        gui.setMouseClickListener(listener);

        setField(gui, "terminal", terminal);
        invokeSetupMouseListener(gui);

        var cap = org.mockito.ArgumentCaptor.forClass(MouseListener.class);
        verify(component).addMouseListener(cap.capture());

        MouseListener registered = cap.getValue();

        MouseEvent ev = new MouseEvent(
                component,
                MouseEvent.MOUSE_CLICKED,
                System.currentTimeMillis(),
                0,
                25,
                35,
                1,
                false,
                MouseEvent.BUTTON1
        );

        registered.mouseClicked(ev);

        verify(listener).onMouseClick(new Position(2, 3));
    }

    @Test
    void nonLeftClickDoesNotCallListener() {
        Screen screen = mock(Screen.class);
        TextGraphics graphics = mock(TextGraphics.class);
        LanternaGUI gui = new LanternaGUI(screen, graphics, 80, 25);

        AWTTerminalFrame terminal = mock(AWTTerminalFrame.class);
        Component component = mock(Component.class);

        when(terminal.getComponent(0)).thenReturn(component);
        when(terminal.getTerminalSize()).thenReturn(new TerminalSize(10, 5));

        when(component.getWidth()).thenReturn(100);
        when(component.getHeight()).thenReturn(50);

        when(component.getLocationOnScreen()).thenReturn(new Point(0, 0));

        MouseClickListener listener = mock(MouseClickListener.class);
        gui.setMouseClickListener(listener);

        setField(gui, "terminal", terminal);
        invokeSetupMouseListener(gui);

        var cap = org.mockito.ArgumentCaptor.forClass(MouseListener.class);
        verify(component).addMouseListener(cap.capture());

        MouseEvent ev = new MouseEvent(
                component,
                MouseEvent.MOUSE_CLICKED,
                System.currentTimeMillis(),
                0,
                25,
                35,
                1,
                false,
                MouseEvent.BUTTON3
        );

        cap.getValue().mouseClicked(ev);

        verifyNoInteractions(listener);
    }

}
