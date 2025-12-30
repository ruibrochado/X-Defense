package com.aor.towerdefense.controller.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.states.menu.OptionsMenuState;
import com.aor.towerdefense.states.menu.PreGameMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.*;

public class MainMenuControllerTest {

    private GUI gui;
    private Navigator navigator;
    private AudioService audio;
    private MainMenuController controller;

    @BeforeEach
    void setUp() {
        gui = mock(GUI.class);
        navigator = mock(Navigator.class);
        audio = mock(AudioService.class);
        controller = new MainMenuController(gui, navigator, audio);
    }

    @Test
    void onPlayChangesStateToPreGameMenu() {
        controller.onPlay();

        verify(navigator, times(1)).changeState(isA(PreGameMenuState.class));
        verifyNoMoreInteractions(navigator);
    }

    @Test
    void onOptionsPushesOptionsMenuState() {
        controller.onOptions();

        verify(navigator, times(1)).pushState(isA(OptionsMenuState.class));
        verifyNoMoreInteractions(navigator);
    }

    @Test
    void onQuitRequestsQuit() {
        controller.onQuit();

        verify(navigator, times(1)).quit();
        verifyNoMoreInteractions(navigator);
    }

    @Test
    void constructorRejectsNullDependencies() {
        assertThrows(NullPointerException.class, () -> new MainMenuController(null, navigator, audio));
        assertThrows(NullPointerException.class, () -> new MainMenuController(gui, null, audio));
        assertThrows(NullPointerException.class, () -> new MainMenuController(gui, navigator, null));
    }
}
