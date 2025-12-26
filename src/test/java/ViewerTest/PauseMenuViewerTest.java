import gui.GUI;
import model.Position;
import org.junit.jupiter.api.Test;
import viewer.menu.MenuImages;
import viewer.menu.PauseMenuViewer;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class PauseMenuViewerTest {

    @Test
    public void testPauseMenuDrawRendersPixels() throws IOException {
        GUI gui = mock(GUI.class);

        PauseMenuViewer viewer = new PauseMenuViewer(MenuImages.PAUSE, new Position(0, 0));
        viewer.draw(gui);

        verify(gui, atLeastOnce()).drawPixel(any(Position.class), anyInt(), anyInt(), anyInt());
        verify(gui, never()).clear();
        verify(gui, never()).refresh();
    }
}
