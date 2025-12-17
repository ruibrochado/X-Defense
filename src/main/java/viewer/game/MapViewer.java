package viewer.game;

import gui.GUI;
import model.Position;
import model.map.MapModel;

import java.awt.image.BufferedImage;

public class MapViewer {
    private final MapModel map;
    private final Position origin;

    public MapViewer(MapModel map, Position origin) {
        this.map = map;
        this.origin = origin;
    }

    public void draw(GUI gui) {
        BufferedImage sprite = map.getSprite();
        if (sprite == null) return;

        for (int x = 0; x < sprite.getWidth(); x++) {
            for (int y = 0; y < sprite.getHeight(); y++) {
                int argb = sprite.getRGB(x, y);

                int alpha = (argb >> 24) & 0xFF;
                int red   = (argb >> 16) & 0xFF;
                int green = (argb >> 8)  & 0xFF;
                int blue  =  argb        & 0xFF;

                if (alpha == 0) continue;

                gui.drawPixel(new Position(origin.getX() + x, origin.getY() + y), red, green, blue);
            }
        }
    }
}
