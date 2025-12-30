package com.aor.towerdefense.gui.widgets;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ButtonTest {

    @Test
    void clickRunsOnlyWhenVisibleAndEnabled() {
        AtomicInteger calls = new AtomicInteger(0);

        Button b = new Button(
                new Position(1, 1),
                "PLAY",
                calls::incrementAndGet,
                Color.WHITE,
                Color.BLACK
        );

        b.click();
        assertEquals(1, calls.get());

        b.setEnabled(false);
        b.click();
        assertEquals(1, calls.get());

        b.setEnabled(true);
        b.setVisible(false);
        b.click();
        assertEquals(1, calls.get());

        b.setVisible(true);
        b.click();
        assertEquals(2, calls.get());
    }

    @Test
    void containsRespectsVisibilityAndEnabledAndBounds() {
        Position pos = new Position(10, 10);
        String text = "PLAY";

        Button b = new Button(pos, text, () -> {}, Color.WHITE, Color.BLACK);

        assertTrue(b.contains(new Position(10, 10)));
        assertTrue(b.contains(new Position(10 + text.length() + 2, 11)));
        assertTrue(b.contains(new Position(10, 9)));

        assertFalse(b.contains(new Position(10 + text.length() + 3, 10)));
        assertFalse(b.contains(new Position(10, 12)));

        b.setEnabled(false);
        assertFalse(b.contains(new Position(10, 10)));

        b.setEnabled(true);
        b.setVisible(false);
        assertFalse(b.contains(new Position(10, 10)));
    }

    @Test
    void drawDelegatesToGuiWithExactConstructorColorsWhenVisible() throws IOException {
        GUI gui = mock(GUI.class);

        Position pos = new Position(3, 4);
        String text = "PLAY";
        Color fg = Color.GREEN;
        Color bg = Color.BLUE1;

        Button b = new Button(pos, text, () -> {}, fg, bg);

        b.setActive(true);
        b.draw(gui);

        verify(gui, times(1)).drawButton(eq(pos), eq(text), eq(true), eq(fg), eq(bg));
        verifyNoMoreInteractions(gui);
    }

    @Test
    void drawDoesNothingWhenInvisible() throws IOException {
        GUI gui = mock(GUI.class);

        Button b = new Button(new Position(3, 4), "PLAY", () -> {}, Color.WHITE, Color.BLACK);
        b.setVisible(false);

        b.draw(gui);

        verifyNoInteractions(gui);
    }
}
