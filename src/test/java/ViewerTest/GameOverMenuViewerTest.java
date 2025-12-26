import gui.GUI;
import model.Position;
import org.junit.jupiter.api.Test;
import viewer.menu.MenuImages;
import viewer.menu.GameOverMenuViewer;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class GameOverMenuViewerTest {

    @Test
    public void testGameOverMenuDrawRendersPixels() throws IOException {
        GUI gui = mock(GUI.class);

        GameOverMenuViewer viewer = new GameOverMenuViewer(MenuImages.GAMEOVER, new Position(0, 0));
        viewer.draw(gui);

        verify(gui, atLeastOnce()).drawPixel(any(Position.class), anyInt(), anyInt(), anyInt());
        verify(gui, never()).clear();
        verify(gui, never()).refresh();
    }
}
