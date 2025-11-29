import gui.GUI;
import model.Position;
import model.Tower;
import viewer.Color;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import viewer.game.TowerViewer;
import java.awt.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.*;


public class TowerViewerTest {
    @Test
    public void drawWithTower() {
        GUI gui = Mockito.mock(GUI.class);
        TowerViewer viewer = new TowerViewer();
        Tower tower = new Tower(5, 6);

        viewer.draw(gui, tower);

        verify(gui).drawRectangle(any(Position.class), eq(1), eq(2), eq(Color.WHITE));
    }

    @Test
    public void drawCallsDrawRectangle() {
        GUI gui = Mockito.mock(GUI.class);
        TowerViewer viewer = new TowerViewer();

        Position pos = new Position(3, 4);

        viewer.draw(gui, pos);

        verify(gui).drawRectangle(any(Position.class), eq(1), eq(2), eq(Color.WHITE));
    }
}
