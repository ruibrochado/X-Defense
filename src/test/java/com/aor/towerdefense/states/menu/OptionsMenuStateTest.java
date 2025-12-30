package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.testutil.FakeGUI;
import com.aor.towerdefense.testutil.StubAudioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OptionsMenuStateTest {

    private FakeGUI gui;
    private Navigator nav;
    private AudioService audio;
    private OptionsMenuState state;

    private static FakeGUI.DrawTextCall lastTextAt(FakeGUI gui, Position pos) {
        FakeGUI.DrawTextCall last = null;
        for (FakeGUI.DrawTextCall c : gui.drawTexts) {
            if (c.pos().equals(pos)) last = c;
        }
        return last;
    }

    @BeforeEach
    void setUp() {
        gui = new FakeGUI(100, 50);
        nav = mock(Navigator.class);
        audio = new StubAudioService(40);
        state = new OptionsMenuState(gui, nav, audio);
    }

    @Test
    void constructorInitializesButtons_and_renderDrawsBackgroundAndVolumeBar() throws IOException {
        state.render();

        assertEquals(3, gui.drawButtons.size());
        assertTrue(gui.drawPixels.size() > 0);

        FakeGUI.DrawTextCall title = lastTextAt(gui, new Position(43, 18));
        assertNotNull(title);
        assertEquals("MUSIC", title.text());

        FakeGUI.DrawTextCall bar = lastTextAt(gui, new Position(35, 20));
        assertNotNull(bar);
        assertTrue(bar.text().contains("40%"));

        verifyNoInteractions(nav);
    }

    @Test
    void clickingButtonsInvokesNavigatorAndUpdatesVolume_thenRenderShowsNewValue() throws IOException {
        assertEquals(40, audio.getVolume());

        // Click "+"
        state.onMouseClick(new Position(54, 22));
        assertEquals(41, audio.getVolume());

        // Click "-"
        state.onMouseClick(new Position(35, 22));
        assertEquals(40, audio.getVolume());

        // Click "BACK"
        state.onMouseClick(new Position(43, 29));
        verify(nav, times(1)).popState();
        verifyNoMoreInteractions(nav);

        gui.drawTexts.clear();
        gui.drawPixels.clear();
        gui.drawButtons.clear();

        state.render();

        FakeGUI.DrawTextCall bar = lastTextAt(gui, new Position(35, 20));
        assertNotNull(bar);
        assertTrue(bar.text().contains("40%"));
    }

    @Test
    void backClickOnlyPopsOnceEvenIfClickedMultipleTimes() {
        state.onMouseClick(new Position(43, 29));
        state.onMouseClick(new Position(43, 29));

        verify(nav, times(2)).popState();
        verifyNoMoreInteractions(nav);
    }

    @Test
    void ignoresClicksOutsideButtons() {
        state.onMouseClick(new Position(0, 0));
        state.onMouseClick(new Position(99, 49));

        verifyNoInteractions(nav);
    }
}
