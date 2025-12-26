import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.PreGameMenuViewer;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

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
        verify(gui).drawText(eq(new Position(10, 17)), eq("CONTROLS"), eq(Color.WHITE), eq(Color.BLACK));

        verify(gui, times(13)).drawText(any(Position.class), anyString(), any(Color.class), any(Color.class));

        verify(gui, never()).clear();
        verify(gui, never()).refresh();
    }
}
