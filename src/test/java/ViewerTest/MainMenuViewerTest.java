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
        GUI gui = Mockito.mock(GUI.class);
        when(gui.getWidth()).thenReturn(120);

        MainMenuViewer viewer = new MainMenuViewer(gui);

        viewer.draw();

        verify(gui).clear();

        verify(gui).drawText(any(Position.class), eq("PLAY"), eq(Color.WHITE), eq(Color.BLACK));

        verify(gui).drawText(any(Position.class), eq("OPTIONS"), eq(Color.WHITE), eq(Color.BLACK));

        verify(gui).drawText(any(Position.class), eq("QUIT"), eq(Color.WHITE), eq(Color.BLACK));

        verify(gui, times(3)).drawText(any(Position.class), anyString(), any(Color.class), any(Color.class));

        verify(gui).refresh();
    }
}
