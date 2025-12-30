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

public class MainMenuStateTest {

    private FakeGUI gui;
    private Navigator nav;
    private AudioService audio;
    private MainMenuState state;

    @BeforeEach
    void setUp() {
        gui = new FakeGUI(90, 35);
        nav = mock(Navigator.class);
        audio = new StubAudioService(50);
        state = new MainMenuState(gui, nav, audio);
    }

    @Test
    void constructorInitializesButtonsAndRenderDrawsBackgroundAndButtons() throws IOException {
        state.render();

        assertEquals(3, gui.drawButtons.size());
        assertTrue(gui.drawPixels.size() > 0);

        assertTrue(gui.cleared);
        assertTrue(gui.refreshed);

        verifyNoInteractions(nav);
    }

    @Test
    void clickingPlayChangesStateToPreGameMenu() {
        state.onMouseClick(new Position(40, 20));

        verify(nav, times(1)).changeState(any(PreGameMenuState.class));
        verifyNoMoreInteractions(nav);
    }

    @Test
    void clickingOptionsPushesOptionsMenu() {
        state.onMouseClick(new Position(40, 24));

        verify(nav, times(1)).pushState(any(OptionsMenuState.class));
        verifyNoMoreInteractions(nav);
    }

    @Test
    void clickingExitRequestsQuit() {
        state.onMouseClick(new Position(40, 28));

        verify(nav, times(1)).quit();
        verifyNoMoreInteractions(nav);
    }

    @Test
    void clicksOutsideButtonsDoNothing() {
        state.onMouseClick(new Position(0, 0));
        state.onMouseClick(new Position(89, 34));

        verifyNoInteractions(nav);
    }
}
