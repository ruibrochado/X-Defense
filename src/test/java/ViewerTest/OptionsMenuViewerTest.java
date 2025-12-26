import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.MenuImages;
import com.aor.towerdefense.viewer.menu.OptionsMenuViewer;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class OptionsMenuViewerTest {

    @Test
    public void testDrawRendersPixels() throws IOException {
        GUI gui = mock(GUI.class);

        OptionsMenuViewer viewer = new OptionsMenuViewer(MenuImages.OPTIONS, new Position(0, 0));
        viewer.draw(gui);

        verify(gui, atLeastOnce()).drawPixel(any(Position.class), anyInt(), anyInt(), anyInt());
        verify(gui, never()).clear();
        verify(gui, never()).refresh();
    }

    @Test
    public void testDrawVolumeBarDrawsText() throws IOException {
        GUI gui = mock(GUI.class);

        OptionsMenuViewer viewer = new OptionsMenuViewer(MenuImages.OPTIONS, new Position(0, 0));
        viewer.drawVolumeBar(gui, 50);

        verify(gui).drawText(eq(new Position(43, 18)), eq("MUSIC"), eq(Color.WHITE), eq(Color.BLACK));
        verify(gui).drawText(eq(new Position(35, 20)), contains("50%"), eq(Color.WHITE), eq(Color.BLACK));
    }
}
