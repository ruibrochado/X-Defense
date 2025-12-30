package com.aor.towerdefense.viewer.game;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.testutil.FakeGUI;
import com.aor.towerdefense.viewer.Color;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HudViewerTest {

    private static void assertHasText(FakeGUI gui, Position pos, String text) {
        assertTrue(gui.drawTexts.stream().anyMatch(c -> c.pos().equals(pos) && c.text().equals(text)));
    }

    @Test
    void drawWritesAllHudTextsAndDrawsSprites() throws IOException {
        HudViewer hud = new HudViewer();
        RecordingGUI gui = new RecordingGUI(100, 50);

        int wave = 2;
        int totalWaves = 5;
        int hp = 123;
        int coins = 456;
        int closeCost = 70;
        int longCost = 105;
        int aoeCost = 130;

        hud.draw(gui, wave, totalWaves, hp, coins, closeCost, longCost, aoeCost);

        assertEquals(8, gui.drawTexts.size());

        assertHasText(gui, new Position(75, 1), "WAVE");
        assertHasText(gui, new Position(75, 3), "2/5");

        assertHasText(gui, new Position(78, 5), "towers");
        assertHasText(gui, new Position(78, 9), "cost: 70");
        assertHasText(gui, new Position(78, 13), "cost: 105");
        assertHasText(gui, new Position(78, 17), "cost: 130");

        assertHasText(gui, new Position(84, 1), "123");
        assertHasText(gui, new Position(84, 3), "456");

        gui.drawTexts.forEach(call -> {
            assertEquals(Color.WHITE, call.fg());
            assertEquals(Color.BLACK, call.bg());
        });

        assertTrue(gui.pixelsAtHpText > 0);

        assertTrue(gui.pixelsAtCoinText > gui.pixelsAtHpText);
    }

    static class RecordingGUI extends FakeGUI {
        int pixelsAtHpText = -1;
        int pixelsAtCoinText = -1;

        RecordingGUI(int width, int height) {
            super(width, height);
        }

        @Override
        public void drawText(Position position, String text, Color textcolor, Color backgroundcolor) {
            if (position.equals(new Position(84, 1))) {
                pixelsAtHpText = drawPixels.size();
            }
            if (position.equals(new Position(84, 3))) {
                pixelsAtCoinText = drawPixels.size();
            }
            super.drawText(position, text, textcolor, backgroundcolor);
        }
    }
}
