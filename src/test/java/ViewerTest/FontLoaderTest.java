import org.junit.jupiter.api.Test;
import viewer.render.FontLoader;
import java.awt.*;
import static org.junit.jupiter.api.Assertions.*;

public class FontLoaderTest {

    @Test
    public void testFontIsLoaded() throws Exception {
        FontLoader loader = new FontLoader();
        Font font = loader.loadFont("square.ttf");

        assertNotNull(font);
        assertEquals(15, font.getSize());
    }
}
