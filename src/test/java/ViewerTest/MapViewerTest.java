import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.map.MapModel;
import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.viewer.game.MapViewer;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

public class MapViewerTest {

    @Test
    public void currentMapUpdatesTest() throws Exception {
        // Isto testa o componente certo: MapModel
        // Requer que os resources maps/map1.png, maps/map2.png, maps/map3.png existam no classpath de testes
        MapModel map = new MapModel(MapNumber.MAP1);
        assertEquals(MapNumber.MAP1, map.getCurrentMap());

        map.setMap(MapNumber.MAP2);
        assertEquals(MapNumber.MAP2, map.getCurrentMap());

        map.setMap(MapNumber.MAP3);
        assertEquals(MapNumber.MAP3, map.getCurrentMap());
    }

    @Test
    public void drawCallsDrawPixel() {
        GUI gui = mock(GUI.class);

        // Teste unitário sem depender de ficheiros de imagem
        MapModel map = mock(MapModel.class);

        BufferedImage img = new BufferedImage(2, 2, BufferedImage.TYPE_INT_ARGB);
        img.setRGB(0, 0, 0xFFFF0000); // opaco
        img.setRGB(1, 0, 0xFF00FF00); // opaco
        img.setRGB(0, 1, 0x00000000); // transparente, deve ser ignorado
        img.setRGB(1, 1, 0xFF0000FF); // opaco

        when(map.getSprite()).thenReturn(img);

        MapViewer viewer = new MapViewer(map, new Position(0, 0));
        viewer.draw(gui);

        // 3 pixels opacos => 3 chamadas
        verify(gui, times(3)).drawPixel(any(Position.class), anyInt(), anyInt(), anyInt());
    }
}
