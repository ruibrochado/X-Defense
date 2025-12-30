package com.aor.towerdefense.viewer.render;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;

public final class FontLoader {

    public Font loadFont(String fontName) throws URISyntaxException, IOException, FontFormatException {
        URL resource = FontLoader.class.getClassLoader().getResource("fonts/" + fontName);
        assert resource != null;
        File fontFile = new File(resource.toURI());
        Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(font);

        return font.deriveFont(Font.PLAIN, 15);
    }
}
