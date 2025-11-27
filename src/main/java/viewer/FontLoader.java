package viewer;

import java.awt.*;
import java.io.File;
import java.net.URL;

public class FontLoader {

    public Font loadFont(String fontName) throws Exception {
        URL resource = FontLoader.class.getClassLoader().getResource("square.ttf");
        File fontFile = new File(resource.toURI());
        Font font =  Font.createFont(Font.TRUETYPE_FONT, fontFile);
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(font);
        Font newfont = font.deriveFont(Font.PLAIN, 24);

        return newfont;
    }
}
