package states;

import gui.GUI;
import model.GameSession;
import model.Position;
import model.map.MapNumber;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class MapStateTest {

    @Test
    public void testRenderCallsClearRefreshAndDrawsButtons() throws IOException {
        GUI gui = mock(GUI.class);
        Navigator navigator = mock(Navigator.class);

        MapState state = new MapState(gui, navigator, MapNumber.MAP1);

        state.render();

        verify(gui, times(1)).clear();

        verify(gui).drawButton(any(Position.class), eq("CLOSE-RANGE"), anyBoolean(), any(), any());
        verify(gui).drawButton(any(Position.class), eq("LONG-RANGE "), anyBoolean(), any(), any());
        verify(gui).drawButton(any(Position.class), eq("    AOE    "), anyBoolean(), any(), any());
        verify(gui).drawButton(any(Position.class), eq("START"), anyBoolean(), any(), any());

        verify(gui, times(1)).refresh();
    }

    @Test
    public void testChangeCurrentMap() throws Exception {
        GUI gui = mock(GUI.class);
        Navigator navigator = mock(Navigator.class);

        MapState state = new MapState(gui, navigator, MapNumber.MAP1);

        GameSession session = getSession(state);
        assertEquals(MapNumber.MAP1, session.getMap().getCurrentMap());

        state.keyPressed(GUI.ACTION.MAP2);
        assertEquals(MapNumber.MAP2, session.getMap().getCurrentMap());

        state.keyPressed(GUI.ACTION.MAP3);
        assertEquals(MapNumber.MAP3, session.getMap().getCurrentMap());
    }

    private static GameSession getSession(MapState state) throws Exception {
        Field f = MapState.class.getDeclaredField("session");
        f.setAccessible(true);
        return (GameSession) f.get(state);
    }
}

