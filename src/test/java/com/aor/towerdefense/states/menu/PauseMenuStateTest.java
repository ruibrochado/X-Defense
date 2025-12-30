package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.states.GameState;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.testutil.FakeGUI;
import com.aor.towerdefense.testutil.StubAudioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PauseMenuStateTest {

    private FakeGUI gui;
    private Navigator nav;
    private AudioService audio;
    private PauseMenuState state;

    @BeforeEach
    void setUp() {
        gui = new FakeGUI(100, 50);
        nav = mock(Navigator.class);
        audio = new StubAudioService(50);
        state = new PauseMenuState(gui, nav, audio);
    }

    @Test
    void renderDrawsBackgroundAndButtons() throws IOException {
        state.render();

        assertEquals(4, gui.drawButtons.size());
        assertTrue(gui.drawPixels.size() > 0);

        verifyNoInteractions(nav);
    }

    @Test
    void clickingButtonsInvokesExpectedNavigatorActions() {
        // Click "RESUME LEVEL"
        state.onMouseClick(new Position(40, 18));

        // Click "RESTART/CHANGE MAP"
        state.onMouseClick(new Position(40, 21));

        // Click "OPTIONS"
        state.onMouseClick(new Position(40, 24));

        // Click "EXIT GAME"
        state.onMouseClick(new Position(40, 27));


        verify(nav, times(1)).popState();
        verify(nav, times(1)).quit();

        ArgumentCaptor<GameState> changeCaptor = ArgumentCaptor.forClass(GameState.class);
        verify(nav, times(1)).changeState(changeCaptor.capture());
        assertNotNull(changeCaptor.getValue());
        assertEquals(ChooseMapMenuState.class, changeCaptor.getValue().getClass());

        ArgumentCaptor<GameState> pushCaptor = ArgumentCaptor.forClass(GameState.class);
        verify(nav, times(1)).pushState(pushCaptor.capture());
        assertNotNull(pushCaptor.getValue());
        assertEquals(OptionsMenuState.class, pushCaptor.getValue().getClass());


    }

    @Test
    void keyPressedOnlyResumesOnPause() {
        state.keyPressed(FakeGUI.ACTION.NONE);
        verify(nav, never()).popState();

        state.keyPressed(FakeGUI.ACTION.PAUSE);
        verify(nav, times(1)).popState();

        verifyNoMoreInteractions(nav);
    }
}
