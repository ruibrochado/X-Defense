import gui.GUI;
import model.Position;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import viewer.Color;
import viewer.menu.GameOverMenuViewer;
import java.io.IOException;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;

public class GameOverMenuViewerTest {

    @Test
    public void testGameOverMenu() throws IOException {
        GUI gui = Mockito.mock(GUI.class);
        GameOverMenuViewer viewer = new GameOverMenuViewer(gui);
        viewer.draw();

        verify(gui).clear();

        verify(gui).drawText(any(Position.class), eq("GAME OVER"), eq(Color.RED), eq(Color.BLACK));
        verify(gui).drawText(any(Position.class), eq("TRY AGAIN"), eq(Color.WHITE), eq(Color.BLACK));
        verify(gui).drawText(any(Position.class), eq("QUIT"), eq(Color.WHITE), eq(Color.BLACK));

        verify(gui, times(3)).drawText(any(Position.class), anyString(), any(Color.class), any(Color.class));
        verify(gui).refresh();
    }
}
