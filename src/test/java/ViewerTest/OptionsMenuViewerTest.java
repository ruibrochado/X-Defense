import gui.GUI;
import model.Position;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import viewer.Color;
import viewer.menu.OptionsMenuViewer;
import java.io.IOException;
import static org.mockito.Mockito.*;

public class OptionsMenuViewerTest {
    @Test
    public void testOptionsMenu() throws IOException {
        GUI gui = Mockito.mock(GUI.class);

        OptionsMenuViewer viewer = new OptionsMenuViewer(gui);

        viewer.draw();

        verify(gui).clear();

        verify(gui).drawText(any(Position.class), eq("OPTIONS"), eq(Color.WHITE), eq(Color.BLACK));

        verify(gui, times(1)).drawText(any(Position.class), anyString(), any(Color.class), any(Color.class));

        verify(gui).refresh();
    }
}
