package com.aor.towerdefense.states;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.states.menu.ChooseMapMenuState;
import com.aor.towerdefense.states.menu.PreGameMenuState;
import com.aor.towerdefense.viewer.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class PreGameMenuStateTest {

    private GUI gui;
    private Navigator navigator;
    private AudioService audio;

    @BeforeEach
    public void setUp() {
        gui = mock(GUI.class);
        navigator = mock(Navigator.class);
        audio = mock(AudioService.class);
    }

    @Test
    public void renderDrawsChooseMenuButton() throws IOException {
        PreGameMenuState state = new PreGameMenuState(gui, navigator, audio);

        state.render();

        verify(gui).clear();
        verify(gui).drawButton(any(Position.class), eq("CHOOSE MENU"), anyBoolean(), any(Color.class), any(Color.class));
        verify(gui).refresh();
    }

    @Test
    public void mouseClickOnChooseMenuNavigatesToChooseMapMenuState() {
        PreGameMenuState state = new PreGameMenuState(gui, navigator, audio);

        // botão está em (40,30)
        state.onMouseClick(new Position(40, 30));

        verify(navigator, times(1)).changeState(isA(ChooseMapMenuState.class));
    }

    @Test
    public void keyPressedDoesNotThrowForAllActions() {
        PreGameMenuState state = new PreGameMenuState(gui, navigator, audio);

        for (GUI.ACTION a : GUI.ACTION.values()) {
            assertDoesNotThrow(() -> state.keyPressed(a));
        }
    }
}
