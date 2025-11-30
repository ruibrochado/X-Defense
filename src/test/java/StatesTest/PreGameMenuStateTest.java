package states;

import gui.GUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.lang.reflect.Field;
import static org.junit.jupiter.api.Assertions.*;


public class PreGameMenuStateTest {

    private GUI gui;
    private GameManager gameManager;

    @BeforeEach
    public void setUp() throws Exception {
        Field instanceField = GameManager.class.getDeclaredField("gameManager");
        instanceField.setAccessible(true);
        instanceField.set(null, null);

        gui = Mockito.mock(GUI.class);
        gameManager = GameManager.get();
        gameManager.init(gui);
    }


    @Test
    public void keyPressedQuitStopsGame() {
        PreGameMenuState state = new PreGameMenuState(gui);
        gameManager.changeState(state);

        state.keyPressed(GUI.ACTION.QUIT);

        assertFalse(gameManager.isRunning());
    }

    @Test
    public void keyPressedPauseChangesToPauseMenuState() {
        PreGameMenuState state = new PreGameMenuState(gui);
        gameManager.changeState(state);

        state.keyPressed(GUI.ACTION.PAUSE);

        assertTrue(gameManager.getState() instanceof PauseMenuState);
    }

    @Test
    public void keyPressedOptionsChangesToOptionsMenuState() {
        PreGameMenuState state = new PreGameMenuState(gui);
        gameManager.changeState(state);

        state.keyPressed(GUI.ACTION.OPTIONS);

        assertTrue(gameManager.getState() instanceof OptionsMenuState);
    }

    @Test
    public void keyPressedPreGameChangesToPreGameMenuState() {
        PreGameMenuState state = new PreGameMenuState(gui);
        gameManager.changeState(state);

        state.keyPressed(GUI.ACTION.PREGAME);

        assertTrue(gameManager.getState() instanceof PreGameMenuState);
    }

    @Test
    public void keyPressedGameOverChangesToGameOverMenuState() {
        PreGameMenuState state = new PreGameMenuState(gui);
        gameManager.changeState(state);

        state.keyPressed(GUI.ACTION.GAMEOVER);

        assertTrue(gameManager.getState() instanceof GameOverMenuState);
    }

    @Test
    public void keyPressedPlayStartsMapAndChangesToMapState() {
        PreGameMenuState state = new PreGameMenuState(gui);
        gameManager.changeState(state);

        state.keyPressed(GUI.ACTION.PLAY);

        assertTrue(gameManager.getState() instanceof MapState);
    }
}
