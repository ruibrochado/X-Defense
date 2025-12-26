package com.aor.towerdefense.viewer.render;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;

import java.awt.image.BufferedImage;

public final class ImageRenderer {
    private ImageRenderer() {
    }

    public static void draw(GUI gui, BufferedImage sprite, Position origin) {
        if (sprite == null) return;

        for (int y = 0; y < sprite.getHeight(); y++) {
            for (int x = 0; x < sprite.getWidth(); x++) {
                int argb = sprite.getRGB(x, y);
                int alpha = (argb >>> 24) & 0xFF;
                if (alpha == 0) continue;

                int red = (argb >>> 16) & 0xFF;
                int green = (argb >>> 8) & 0xFF;
                int blue = argb & 0xFF;

                gui.drawPixel(new Position(origin.getX() + x, origin.getY() + y), red, green, blue);
            }
        }
    }
}
