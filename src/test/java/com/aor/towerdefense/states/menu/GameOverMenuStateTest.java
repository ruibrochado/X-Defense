package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.testutil.FakeGUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GameOverMenuStateTest {

    private FakeGUI gui;
    private Navigator nav;
    private AudioService audio;
    private GameOverMenuState state;

    @BeforeEach
    void setUp() {
        gui = new FakeGUI(120, 60);
        nav = mock(Navigator.class);
        audio = mock(AudioService.class);
        state = new GameOverMenuState(gui, nav, audio);
    }

    @Test
    void renderDrawsBackgroundAndButtons() throws IOException {
        state.render();

        assertEquals(2, gui.drawButtons.size());
        assertTrue(gui.drawPixels.size() > 0);

        assertTrue(gui.drawButtons.stream().anyMatch(b ->
                b.pos().equals(new Position(40, 21)) && b.text().equals("PLAY AGAIN")
        ));
        assertTrue(gui.drawButtons.stream().anyMatch(b ->
                b.pos().equals(new Position(43, 24)) && b.text().equals("QUIT")
        ));

        verifyNoInteractions(nav);
    }

    @Test
    void clickingPlayAgainChangesStateToChooseMapMenuState() {
        state.onMouseClick(new Position(40, 21));

        verify(nav, times(1)).changeState(any(ChooseMapMenuState.class));
    }

    @Test
    void clickingQuitRequestsQuit() {
        state.onMouseClick(new Position(43, 24));

        verify(nav, times(1)).quit();
        verifyNoMoreInteractions(nav);
    }

    @Test
    void clickingOutsideDoesNothing() {
        state.onMouseClick(new Position(0, 0));
        state.onMouseClick(new Position(119, 59));

        verifyNoInteractions(nav);
    }
}
