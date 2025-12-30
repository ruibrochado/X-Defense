package com.aor.towerdefense.controller.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.states.menu.ChooseMapMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.*;

public class EndMenuControllerTest {

    private GUI gui;
    private Navigator navigator;
    private AudioService audio;
    private EndMenuController controller;

    @BeforeEach
    void setUp() {
        gui = mock(GUI.class);
        navigator = mock(Navigator.class);
        audio = mock(AudioService.class);
        controller = new EndMenuController(gui, navigator, audio);
    }

    @Test
    void onQuitCallsNavigatorQuit() {
        controller.onQuit();
        verify(navigator, times(1)).quit();
        verifyNoMoreInteractions(navigator);
    }

    @Test
    void onBackToMapSelectChangesStateToChooseMapMenu() {
        controller.onBackToMapSelect();
        verify(navigator, times(1)).changeState(isA(ChooseMapMenuState.class));
    }

    @Test
    void onResetCampaignAndBackToMapSelectResetsCampaignThenChangesState() {
        controller.onResetCampaignAndBackToMapSelect();

        InOrder inOrder = inOrder(navigator);
        inOrder.verify(navigator, times(1)).resetCampaign();
        inOrder.verify(navigator, times(1)).changeState(isA(ChooseMapMenuState.class));
    }

    @Test
    void constructorRejectsNullDependencies() {
        assertThrows(NullPointerException.class, () -> new EndMenuController(null, navigator, audio));
        assertThrows(NullPointerException.class, () -> new EndMenuController(gui, null, audio));
        assertThrows(NullPointerException.class, () -> new EndMenuController(gui, navigator, null));
    }
}
