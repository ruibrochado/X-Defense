package states;

import gui.GUI;
import model.map.MapNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.*;

public class PreGameMenuStateTest {

    private GUI gui;
    private Navigator navigator;

    @BeforeEach
    public void setUp() {
        gui = mock(GUI.class);
        navigator = mock(Navigator.class);
    }

    @Test
    public void keyPressedQuitCallsNavigatorQuit() {
        PreGameMenuState state = new PreGameMenuState(gui, navigator);

        state.keyPressed(GUI.ACTION.QUIT);

        verify(navigator, times(1)).quit();
        verifyNoMoreInteractions(navigator);
    }

    @Test
    public void keyPressedPauseDoesNothing() {
        PreGameMenuState state = new PreGameMenuState(gui, navigator);

        state.keyPressed(GUI.ACTION.PAUSE);

        verifyNoInteractions(navigator);
    }

    @Test
    public void keyPressedOptionsChangesToOptionsMenuState() {
        PreGameMenuState state = new PreGameMenuState(gui, navigator);

        assertDoesNotThrow(() -> state.keyPressed(GUI.ACTION.OPTIONS));

        verify(navigator, times(1)).changeState(isA(OptionsMenuState.class));
    }

    @Test
    public void keyPressedPreGameChangesToPreGameMenuState() {
        PreGameMenuState state = new PreGameMenuState(gui, navigator);

        assertDoesNotThrow(() -> state.keyPressed(GUI.ACTION.PREGAME));

        verify(navigator, times(1)).changeState(isA(PreGameMenuState.class));
    }

    @Test
    public void keyPressedGameOverChangesToGameOverMenuState() {
        PreGameMenuState state = new PreGameMenuState(gui, navigator);

        assertDoesNotThrow(() -> state.keyPressed(GUI.ACTION.GAMEOVER));

        verify(navigator, times(1)).changeState(isA(GameOverMenuState.class));
    }

    @Test
    public void keyPressedPlayStartsMap1() {
        PreGameMenuState state = new PreGameMenuState(gui, navigator);

        state.keyPressed(GUI.ACTION.PLAY);

        verify(navigator, times(1)).startMap(MapNumber.MAP1);
        verifyNoMoreInteractions(navigator);
    }
}
