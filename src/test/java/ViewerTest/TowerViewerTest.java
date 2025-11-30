import gui.GUI;
import model.Position;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import viewer.Color;
import viewer.game.TowerViewer;

import static org.mockito.Mockito.*;

public class TowerViewerTest {

    @Test
    public void drawCallsDrawCharFourTimesInBlack() {
        GUI gui = Mockito.mock(GUI.class);
        TowerViewer viewer = new TowerViewer();

        Position topLeft = new Position(10, 5);

        viewer.draw(gui, topLeft);

        verify(gui, times(4)).drawChar(
                any(Position.class),
                anyChar(),
                eq(Color.BLACK)
        );
    }
}
