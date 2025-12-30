package com.aor.towerdefense.states;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.input.MouseClickListener;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.states.menu.FinalMenuState;
import com.aor.towerdefense.states.menu.LevelWonMenuState;
import com.aor.towerdefense.states.menu.MainMenuState;
import com.aor.towerdefense.testutil.FakeGUI;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class GameManagerTest {

    @Test
    void constructorInitializesMainMenuAndMouseListenerAndFlags() {
        FakeGUI gui = new FakeGUI(90, 35);
        AudioService audio = new StubAudio();

        GameManager gm = new GameManager(gui, audio);

        assertNotNull(gm.getState());
        assertTrue(gm.getState() instanceof MainMenuState);

        assertFalse(gm.quitRequest());

        assertNotNull(gui.getMouseClickListener());
        assertSame(gm.getState(), gui.getMouseClickListener());
    }

    @Test
    void quitSetsQuitRequestFlag() {
        FakeGUI gui = new FakeGUI(90, 35);
        GameManager gm = new GameManager(gui, new StubAudio());

        assertFalse(gm.quitRequest());
        gm.quit();
        assertTrue(gm.quitRequest());
    }

    @Test
    void changeStateActivatesAndSetsMouseListenerDependingOnInterface() {
        FakeGUI gui = new FakeGUI(90, 35);
        GameManager gm = new GameManager(gui, new StubAudio());

        PlainState s1 = new PlainState();
        gm.changeState(s1);
        assertSame(s1, gm.getState());
        assertNull(gui.getMouseClickListener());

        ClickState s2 = new ClickState();
        gm.changeState(s2);
        assertSame(s2, gm.getState());
        assertSame(s2, gui.getMouseClickListener());
    }

    @Test
    void changeStateRejectsNull() {
        FakeGUI gui = new FakeGUI(90, 35);
        GameManager gm = new GameManager(gui, new StubAudio());

        assertThrows(NullPointerException.class, () -> gm.changeState(null));
    }

    @Test
    void pushStateStoresPreviousAndPopRestoresIt() {
        FakeGUI gui = new FakeGUI(90, 35);
        GameManager gm = new GameManager(gui, new StubAudio());

        PlainState base = new PlainState();
        gm.changeState(base);
        assertSame(base, gm.getState());
        assertNull(gui.getMouseClickListener());

        ClickState overlay = new ClickState();
        gm.pushState(overlay);
        assertSame(overlay, gm.getState());
        assertSame(overlay, gui.getMouseClickListener());

        gm.popState();
        assertSame(base, gm.getState());
        assertNull(gui.getMouseClickListener());
    }

    @Test
    void popStateDoesNothingWhenStackEmpty() {
        FakeGUI gui = new FakeGUI(90, 35);
        GameManager gm = new GameManager(gui, new StubAudio());

        PlainState s = new PlainState();
        gm.changeState(s);

        gm.popState();
        assertSame(s, gm.getState());
    }

    @Test
    void clearHistoryPreventsGoingBack() {
        FakeGUI gui = new FakeGUI(90, 35);
        GameManager gm = new GameManager(gui, new StubAudio());

        PlainState base = new PlainState();
        gm.changeState(base);

        ClickState top = new ClickState();
        gm.pushState(top);
        assertSame(top, gm.getState());

        gm.clearHistory();
        gm.popState();

        assertSame(top, gm.getState());
    }

    @Test
    void resetCampaignClearsCompletedMapsAndIsMapCompletedReflectsThat() {
        FakeGUI gui = new FakeGUI(90, 35);
        GameManager gm = new GameManager(gui, new StubAudio());

        assertFalse(gm.isMapCompleted(MapNumber.MAP1));

        gm.onLevelWon(MapNumber.MAP1);
        assertTrue(gm.isMapCompleted(MapNumber.MAP1));

        gm.resetCampaign();
        assertFalse(gm.isMapCompleted(MapNumber.MAP1));
    }

    @Test
    void onLevelWonChoosesLevelWonUntilAllMapsThenFinalMenu() {
        FakeGUI gui = new FakeGUI(90, 35);
        GameManager gm = new GameManager(gui, new StubAudio());

        gm.resetCampaign();

        gm.onLevelWon(MapNumber.MAP1);
        assertTrue(gm.getState() instanceof LevelWonMenuState);

        gm.onLevelWon(MapNumber.MAP2);
        assertTrue(gm.getState() instanceof LevelWonMenuState);

        gm.onLevelWon(MapNumber.MAP3);
        assertTrue(gm.getState() instanceof FinalMenuState);
    }

    @Test
    void startMapChangesStateToMapState() throws IOException {
        FakeGUI gui = new FakeGUI(90, 35);
        GameManager gm = new GameManager(gui, new StubAudio());

        gm.startMap(MapNumber.MAP1);

        assertNotNull(gm.getState());
        assertTrue(gm.getState() instanceof MapState);

        assertNotNull(gui.getMouseClickListener());
        assertSame(gm.getState(), gui.getMouseClickListener());
    }

    private static final class StubAudio implements AudioService {
        private int volume = 50;

        @Override
        public void playLoop(String resourcePath) {
        }

        @Override
        public void stop() {
        }

        @Override
        public int getVolume() {
            return volume;
        }

        @Override
        public void setVolume(int volume0to100) {
            this.volume = volume0to100;
        }
    }

    private static final class PlainState implements GameState {
        @Override
        public void render() {
        }

        @Override
        public void step(long time) {
        }
    }

    private static final class ClickState implements GameState, MouseClickListener {
        boolean clicked = false;

        @Override
        public void render() {
        }

        @Override
        public void step(long time) {
        }

        @Override
        public void onMouseClick(Position position) {
            clicked = true;
        }
    }
}
