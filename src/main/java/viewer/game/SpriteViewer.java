package viewer.game;

import gui.GUI;
import model.Position;

import javax.imageio.ImageIO;
import javax.lang.model.util.Elements;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class SpriteViewer {
    private final BufferedImage sprite;
    private final Position origin;

    public SpriteViewer(String resourcePath, Position origin) throws IOException {
        this.sprite = loadSprite(resourcePath);
        this.origin = origin;
    }

    private BufferedImage loadSprite(String resourcePath) throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath);
        if (is == null) {
            throw new IllegalStateException("Map image not found. Path " + resourcePath);
        }
        return ImageIO.read(is);
    }

    public void draw(GUI gui) {
        if (sprite == null) return;

        for (int x = 0; x < sprite.getWidth(); x++) {
            for (int y = 0; y < sprite.getHeight(); y++) {

                int argb = sprite.getRGB(x, y);

                int alpha = (argb >> 24) & 0xFF;
                int red   = (argb >> 16) & 0xFF;
                int green = (argb >> 8)  & 0xFF;
                int blue  =  argb        & 0xFF;

                if (alpha == 0) continue;

                gui.drawPixel(
                        new Position(origin.getX() + x, origin.getY() + y),
                        red, green, blue
                );
            }
        }
    }
}
