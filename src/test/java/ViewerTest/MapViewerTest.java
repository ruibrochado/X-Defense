import gui.GUI;
import model.Position;
import model.map.MapNumber;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import viewer.game.MapViewer;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class MapViewerTest {

    @Test
    public void currentMapUpdatesTest() throws Exception {
        MapViewer viewer = new MapViewer(MapNumber.MAP1, new Position(0, 0));
        assertEquals(MapNumber.MAP1, viewer.getCurrentMap());
        viewer.setMap(MapNumber.MAP2);
        assertEquals(MapNumber.MAP2, viewer.getCurrentMap());
        viewer.setMap(MapNumber.MAP3);
        assertEquals(MapNumber.MAP3, viewer.getCurrentMap());
    }

    @Test
    public void drawCallsDrawPixelText() throws Exception {
        GUI gui = Mockito.mock(GUI.class);
        MapViewer viewer = new MapViewer(MapNumber.MAP1, new Position(0, 0));
        viewer.draw(gui);

        verify(gui, atLeastOnce()).drawPixel(any(Position.class), anyInt(), anyInt(), anyInt());
    }

}
