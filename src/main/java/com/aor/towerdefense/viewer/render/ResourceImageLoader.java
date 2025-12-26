package com.aor.towerdefense.viewer.render;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public final class ResourceImageLoader {
    private ResourceImageLoader() {
    }

    public static BufferedImage load(String resourcePath) throws IOException {
        try (InputStream is = ResourceImageLoader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) throw new IllegalStateException("Resource not found: " + resourcePath);
            return ImageIO.read(is);
        }
    }
}
