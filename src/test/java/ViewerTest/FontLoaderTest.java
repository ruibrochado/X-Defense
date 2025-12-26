import com.aor.towerdefense.viewer.render.FontLoader;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class FontLoaderTest {

    @Test
    public void testFontIsLoaded() throws Exception {
        FontLoader loader = new FontLoader();
        Font font = loader.loadFont("square.ttf");

        assertNotNull(font);
        assertEquals(15, font.getSize());
    }
}
