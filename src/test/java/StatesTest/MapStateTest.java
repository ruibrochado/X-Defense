package states;
import gui.GUI;
import model.Position;
import model.Tower;
import model.map.MapNumber;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import viewer.Color;
import viewer.game.MapViewer;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class MapStateTest {

    @Test
    public void testDraw() throws IOException {
        GUI gui = Mockito.mock(GUI.class);
        MapViewer mapViewer = Mockito.mock(MapViewer.class);
        MapState state = new MapState(gui, mapViewer);
        state.menu();

        verify(gui).clear();

        verify(mapViewer).draw(gui);

        verify(gui).drawText(any(Position.class), eq("Q quit"),           eq(Color.RED), eq(Color.BLACK));
        verify(gui).drawText(any(Position.class), eq("1,2,3 change map"), eq(Color.RED), eq(Color.BLACK));
        verify(gui).drawText(any(Position.class), eq("P play menu"),      eq(Color.RED), eq(Color.BLACK));
        verify(gui).drawText(any(Position.class), eq("O options menu"),   eq(Color.RED), eq(Color.BLACK));
        verify(gui).drawText(any(Position.class), eq("ESC pause game"),   eq(Color.RED), eq(Color.BLACK));
        verify(gui).drawText(any(Position.class), eq("L GameOver menu"),  eq(Color.RED), eq(Color.BLACK));
        verify(gui).drawText(any(Position.class), eq("k PreGame menu"),   eq(Color.RED), eq(Color.BLACK));

        verify(gui, times(7)).drawText(any(Position.class), anyString(), any(Color.class), any(Color.class));

        verify(gui).drawButton(any(Position.class), eq("TOWER"), anyBoolean(), any(Color.class), any(Color.class));

        verify(gui).refresh();
    }

    @Test
    public void testChangeCurrentMap() throws IOException {
        GUI gui = Mockito.mock(GUI.class);
        MapViewer mapViewer = Mockito.mock(MapViewer.class);

        MapState state = new MapState(gui, mapViewer);

        state.keyPressed(GUI.ACTION.MAP1);
        state.keyPressed(GUI.ACTION.MAP2);
        state.keyPressed(GUI.ACTION.MAP3);

        verify(mapViewer).setMap(MapNumber.MAP1);
        verify(mapViewer).setMap(MapNumber.MAP2);
        verify(mapViewer).setMap(MapNumber.MAP3);
    }

}

