package com.aor.towerdefense.viewer.game;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.testutil.FakeGUI;
import com.aor.towerdefense.viewer.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RangeOverlayViewerTest {

    private static boolean hasOverlayAt(FakeGUI gui, int x, int y, Color overlayBg) {
        return gui.drawTexts.stream().anyMatch(c ->
                c.pos().getX() == x &&
                        c.pos().getY() == y &&
                        " ".equals(c.text()) &&
                        c.fg() == Color.BLACK &&
                        c.bg() == overlayBg
        );
    }

    @Test
    void drawIncludesPointsAtExactRangeDistanceAndExcludesOutside() {
        FakeGUI gui = new FakeGUI(20, 20);
        RangeOverlayViewer viewer = new RangeOverlayViewer();

        int mapW = 6, mapH = 6;
        Position center = new Position(2, 2);
        int range = 2;

        viewer.draw(gui, mapW, mapH, center, range, Color.GREY);

        assertTrue(hasOverlayAt(gui, 4, 2, Color.GREY));
        assertTrue(hasOverlayAt(gui, 2, 4, Color.GREY));

        assertFalse(gui.drawTexts.stream().anyMatch(c ->
                c.pos().getX() == 5 && c.pos().getY() == 2
        ));
    }

    @Test
    void drawWithHugeRangeDrawsExactlyAllMapCellsAndNothingOutsideBounds() {
        FakeGUI gui = new FakeGUI(20, 20);
        RangeOverlayViewer viewer = new RangeOverlayViewer();

        int mapW = 3, mapH = 3;
        Position center = new Position(1, 1);

        viewer.draw(gui, mapW, mapH, center, 100, Color.RED);

        assertEquals(mapW * mapH, gui.drawTexts.size());

        assertTrue(gui.drawTexts.stream().allMatch(c -> {
            int x = c.pos().getX();
            int y = c.pos().getY();
            return x >= 0 && x < mapW && y >= 0 && y < mapH;
        }));

        assertTrue(gui.drawTexts.stream().allMatch(c -> " ".equals(c.text()) && c.fg() == Color.BLACK && c.bg() == Color.RED));
    }
}
