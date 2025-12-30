package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.states.GameState;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.testutil.FakeGUI;
import com.aor.towerdefense.testutil.StubAudioService;
import com.aor.towerdefense.viewer.Color;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.EnumSet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ChooseMapMenuStateTest {

    private static void assertHasButton(
            FakeGUI gui,
            Position pos,
            String text,
            Color textColor,
            Color bgColor
    ) {
        assertTrue(gui.drawButtons.stream().anyMatch(b ->
                b.pos().equals(pos) &&
                        b.text().equals(text) &&
                        b.textColor().equals(textColor) &&
                        b.bgColor().equals(bgColor)
        ));
    }

    @Test
    void renderDrawsHeaderAndThreeButtonsWithCorrectLabelsAndColors() throws IOException {
        FakeGUI gui = new FakeGUI(100, 40);
        SpyNavigator nav = new SpyNavigator();
        nav.completed.add(MapNumber.MAP2); // só o MAP2 está completo
        AudioService audio = new StubAudioService(50);

        ChooseMapMenuState state = new ChooseMapMenuState(gui, nav, audio);

        state.render();

        assertTrue(gui.drawTexts.stream().anyMatch(t ->
                t.pos().equals(new Position(41, 5)) &&
                        t.text().equals("CHOOSE MAP:") &&
                        t.fg().equals(Color.WHITE) &&
                        t.bg().equals(Color.BLACK)
        ));

        assertEquals(3, gui.drawButtons.size());

        assertHasButton(gui,
                new Position(38, 15),
                "[ ] MAP 1 (EASY)",
                Color.WHITE,
                Color.BLACK
        );

        assertHasButton(gui,
                new Position(38, 18),
                "[X] MAP 2 (MEDIUM)",
                Color.GREEN,
                Color.BLACK
        );

        assertHasButton(gui,
                new Position(38, 21),
                "[ ] MAP 3 (HARD)",
                Color.WHITE,
                Color.BLACK
        );
    }

    @Test
    void clickingButtonsStartsCorrespondingMap() {
        FakeGUI gui = new FakeGUI(100, 40);
        SpyNavigator nav = new SpyNavigator();
        AudioService audio = new StubAudioService(50);

        ChooseMapMenuState state = new ChooseMapMenuState(gui, nav, audio);

        state.onMouseClick(new Position(38, 15));
        assertEquals(MapNumber.MAP1, nav.lastStarted);

        state.onMouseClick(new Position(38, 18));
        assertEquals(MapNumber.MAP2, nav.lastStarted);

        state.onMouseClick(new Position(38, 21));
        assertEquals(MapNumber.MAP3, nav.lastStarted);
    }

    static class SpyNavigator implements Navigator {
        final EnumSet<MapNumber> completed = EnumSet.noneOf(MapNumber.class);
        MapNumber lastStarted = null;

        @Override
        public void startMap(MapNumber mapNumber) {
            lastStarted = mapNumber;
        }

        @Override
        public boolean isMapCompleted(MapNumber mapNumber) {
            return completed.contains(mapNumber);
        }

        @Override
        public void changeState(GameState state) {
        }

        @Override
        public void quit() {
        }

        @Override
        public void pushState(GameState state) {
        }

        @Override
        public void popState() {
        }

        @Override
        public void clearHistory() {
        }

        @Override
        public void onLevelWon(MapNumber mapNumber) {
        }

        @Override
        public void resetCampaign() {
        }
    }
}
