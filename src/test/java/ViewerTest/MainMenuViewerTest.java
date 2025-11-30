import gui.GUI;
import model.Position;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import viewer.Color;
import viewer.menu.MainMenuViewer;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class MainMenuViewerTest {

    @Test
    public void testMainMenu() throws IOException {
        GUI gui = mock(GUI.class);
        when(gui.getWidth()).thenReturn(80);
        MainMenuViewer viewer = new MainMenuViewer(gui);
        viewer.draw();

        verify(gui).clear();

        verify(gui, atLeastOnce()).drawPixel(any(Position.class), anyInt(), anyInt(), anyInt());

    }
}
