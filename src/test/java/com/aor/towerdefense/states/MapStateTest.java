package com.aor.towerdefense.states;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.states.menu.PauseMenuState;
import com.aor.towerdefense.viewer.Color;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class MapStateTest {

    @Test
    public void testRenderCallsClearRefreshAndDrawsButtons() throws IOException {
        GUI gui = mock(GUI.class);
        Navigator navigator = mock(Navigator.class);
        AudioService audio = mock(AudioService.class);

        MapState state = new MapState(gui, navigator, MapNumber.MAP1, audio);

        state.render();

        verify(gui, times(1)).clear();

        verify(gui).drawButton(any(Position.class), eq("CLOSE-RANGE"), anyBoolean(), any(Color.class), any(Color.class));
        verify(gui).drawButton(any(Position.class), eq("LONG-RANGE "), anyBoolean(), any(Color.class), any(Color.class));
        verify(gui).drawButton(any(Position.class), eq("    AOE    "), anyBoolean(), any(Color.class), any(Color.class));
        verify(gui).drawButton(any(Position.class), eq("START"), anyBoolean(), any(Color.class), any(Color.class));

        verify(gui, times(1)).refresh();
    }

    @Test
    public void testPauseActionPushesPauseMenuState() throws IOException {
        GUI gui = mock(GUI.class);
        Navigator navigator = mock(Navigator.class);
        AudioService audio = mock(AudioService.class);

        MapState state = new MapState(gui, navigator, MapNumber.MAP1, audio);

        assertDoesNotThrow(() -> state.keyPressed(GUI.ACTION.PAUSE));

        verify(navigator, times(1)).pushState(isA(PauseMenuState.class));
    }
}
