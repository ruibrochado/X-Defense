package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.testutil.FakeGUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FinalMenuStateTest {

    private FakeGUI gui;
    private Navigator nav;
    private AudioService audio;
    private FinalMenuState state;

    @BeforeEach
    void setUp() {
        gui = new FakeGUI(120, 60);
        nav = mock(Navigator.class);
        audio = mock(AudioService.class);
        state = new FinalMenuState(gui, nav, audio);
    }

    @Test
    void renderDrawsBackgroundAndBothButtons() throws IOException {
        state.render();

        assertEquals(2, gui.drawButtons.size());
        assertTrue(gui.drawPixels.size() > 0);

        assertTrue(gui.drawButtons.stream().anyMatch(b ->
                b.pos().equals(new Position(40, 29)) && b.text().equals("TRY AGAIN")
        ));
        assertTrue(gui.drawButtons.stream().anyMatch(b ->
                b.pos().equals(new Position(42, 31)) && b.text().equals("QUIT")
        ));

        assertTrue(gui.cleared);
        assertTrue(gui.refreshed);

        verifyNoInteractions(nav);
    }

    @Test
    void clickingTryAgainResetsCampaignAndChangesStateToChooseMapMenuState() {
        state.onMouseClick(new Position(40, 29));

        InOrder inOrder = inOrder(nav);
        inOrder.verify(nav, times(1)).resetCampaign();
        inOrder.verify(nav, times(1)).changeState(any(ChooseMapMenuState.class));
        inOrder.verifyNoMoreInteractions();
    }

    @Test
    void clickingQuitCallsNavigatorQuit() {
        state.onMouseClick(new Position(42, 31));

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
