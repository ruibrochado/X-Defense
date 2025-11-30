import gui.GUI;
import model.Position;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import viewer.Color;
import viewer.menu.PreGameMenuViewer;
import java.io.IOException;
import static org.mockito.Mockito.*;

public class PreGameMenuViewerTest {
    @Test
    public void testPreGameMenu() throws IOException {
        GUI gui = Mockito.mock(GUI.class);
        PreGameMenuViewer viewer = new PreGameMenuViewer(gui);
        viewer.draw();

        verify(gui).clear();

        verify(gui).drawText(any(Position.class), eq("ESSENTIAL KEYS:"), eq(Color.WHITE), eq(Color.BLACK));
        verify(gui).drawText(any(Position.class), eq("MAIN GOAL:"), eq(Color.WHITE), eq(Color.BLACK));

        verify(gui, times(2)).drawText(any(Position.class), anyString(), any(Color.class), any(Color.class));
        verify(gui).refresh();
    }
}
