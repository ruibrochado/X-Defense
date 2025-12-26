import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.menu.GameOverMenuViewer;
import com.aor.towerdefense.viewer.menu.MenuImages;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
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
