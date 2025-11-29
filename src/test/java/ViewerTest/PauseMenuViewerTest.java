import gui.GUI;
import model.Position;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import viewer.Color;
import viewer.menu.PauseMenuViewer;
import java.io.IOException;
import static org.mockito.Mockito.*;

public class PauseMenuViewerTest {
    @Test
    public void testPauseMenu() throws IOException {
        GUI gui = Mockito.mock(GUI.class);
        PauseMenuViewer viewer = new PauseMenuViewer(gui);
        viewer.draw();

        verify(gui).clear();

        verify(gui).drawText(any(Position.class), eq("PAUSE MENU"), eq(Color.WHITE), eq(Color.BLACK));

        verify(gui, times(1)).drawText(any(Position.class), anyString(), any(Color.class), any(Color.class));

        verify(gui).refresh();
    }
}
