import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.menu.MainMenuViewer;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

public class MainMenuViewerTest {

    @Test
    public void testMainMenuDrawRendersPixels() throws IOException {
        GUI gui = mock(GUI.class);
        when(gui.getWidth()).thenReturn(80);

        MainMenuViewer viewer = new MainMenuViewer(gui);
        viewer.draw();

        verify(gui, atLeastOnce()).drawPixel(any(Position.class), anyInt(), anyInt(), anyInt());
        verify(gui, never()).clear();
        verify(gui, never()).refresh();
    }
}
