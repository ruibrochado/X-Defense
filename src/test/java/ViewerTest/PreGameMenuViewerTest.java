import gui.GUI;
import model.Position;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import viewer.Color;
import viewer.menu.PreGameMenuViewer;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class PreGameMenuViewerTest {

    @Test
    public void testPreGameMenuDrawsExpectedTexts() throws IOException {
        GUI gui = Mockito.mock(GUI.class);

        PreGameMenuViewer viewer = new PreGameMenuViewer(gui);
        viewer.draw();

        verify(gui).drawText(eq(new Position(10, 5)), eq("MAIN GOAL"), eq(Color.WHITE), eq(Color.BLACK));
        verify(gui).drawText(eq(new Position(10, 12)), eq("CONTROLS"), eq(Color.WHITE), eq(Color.BLACK));

        // o viewer desenha 9 linhas no total
        verify(gui, times(9)).drawText(any(Position.class), anyString(), any(Color.class), any(Color.class));

        verify(gui, never()).clear();
        verify(gui, never()).refresh();
    }
}
