package com.aor.towerdefense.gui.widgets;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.testutil.FakeGUI;
import com.aor.towerdefense.viewer.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ButtonAndManagerTest {

    @Test
    void containsRespectsVisibilityAndEnabledAndBounds() {
        Button b = new Button(new Position(10, 10), "PLAY", () -> {
        }, Color.WHITE, Color.BLACK);

        assertTrue(b.contains(new Position(10, 10)));
        assertTrue(b.contains(new Position(10, 9)));
        assertTrue(b.contains(new Position(10 + "PLAY".length() + 2, 11)));

        assertFalse(b.contains(new Position(9, 10)));
        assertFalse(b.contains(new Position(100, 10)));
        assertFalse(b.contains(new Position(10, 12)));

        b.setVisible(false);
        assertFalse(b.contains(new Position(10, 10)));

        b.setVisible(true);
        b.setEnabled(false);
        assertFalse(b.contains(new Position(10, 10)));
    }

    @Test
    void clickRunsOnClickOnlyWhenVisibleAndEnabled() {
        final int[] calls = {0};
        Button b = new Button(new Position(1, 1), "X", () -> calls[0]++, Color.WHITE, Color.BLACK);

        b.click();
        assertEquals(1, calls[0]);

        b.setEnabled(false);
        b.click();
        assertEquals(1, calls[0]);

        b.setEnabled(true);
        b.setVisible(false);
        b.click();
        assertEquals(1, calls[0]);
    }

    @Test
    void managerActivatesOnlyOneButtonAtATimeAndDeactivatesOnOutsideClick() throws Exception {
        ButtonManager bm = new ButtonManager();
        FakeGUI gui = new FakeGUI(100, 50);

        Button b1 = new Button(new Position(5, 5), "A", () -> {
        }, Color.WHITE, Color.BLACK);
        Button b2 = new Button(new Position(10, 5), "B", () -> {
        }, Color.WHITE, Color.BLACK);
        bm.addButton(b1);
        bm.addButton(b2);

        bm.handleMouseClick(new Position(5, 5));
        bm.drawButtons(gui);
        assertEquals(2, gui.drawButtons.size());
        assertTrue(gui.drawButtons.get(0).active());

        gui.drawButtons.clear();
        bm.handleMouseClick(new Position(10, 5));
        bm.drawButtons(gui);
        assertFalse(gui.drawButtons.get(0).active());
        assertTrue(gui.drawButtons.get(1).active());

        gui.drawButtons.clear();
        bm.handleMouseClick(new Position(0, 0));
        bm.drawButtons(gui);
        assertFalse(gui.drawButtons.get(0).active());
        assertFalse(gui.drawButtons.get(1).active());
    }
}
