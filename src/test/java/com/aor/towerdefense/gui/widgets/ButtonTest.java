package com.aor.towerdefense.gui.widgets;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ButtonTest {

    @Test
    void isEnabledReflectsStateChanges() {
        Button b = new Button(new Position(1, 1), "PLAY", () -> {
        }, Color.WHITE, Color.BLACK);

        assertTrue(b.isEnabled());

        b.setEnabled(false);
        assertFalse(b.isEnabled());

        b.setEnabled(true);
        assertTrue(b.isEnabled());
    }

    @Test
    void gettersReturnConstructorColors() {
        Button b = new Button(new Position(1, 1), "PLAY", () -> {
        }, Color.GREEN, Color.BLUE1);

        assertNotNull(b.getTextColor());
        assertNotNull(b.getBgColor());

        assertEquals(Color.GREEN, b.getTextColor());
        assertEquals(Color.BLUE1, b.getBgColor());
    }
}
