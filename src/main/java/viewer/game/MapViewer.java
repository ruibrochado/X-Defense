package viewer.game;

import gui.GUI;
import model.Position;
import model.map.MapNumber;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class MapViewer {
    private BufferedImage sprite;
    private MapNumber currentMap;
    private final Position origin;
    // English comment: true = you can place a tower here
    private boolean[][] buildable;

    public MapViewer(MapNumber initialMap, Position origin) throws IOException {
        this.origin = origin;
        setMap(initialMap);
    }

    private BufferedImage loadSprite(String resourcePath) throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath);
        if (is == null) {
            throw new IllegalStateException("Map image not found. Path " + resourcePath);
        }
        return ImageIO.read(is);
    }

    public void setMap(MapNumber newMap) throws IOException {
        this.currentMap = newMap;
        this.sprite = loadSprite(newMap.getResourcePath());

        this.buildable = new boolean[sprite.getHeight()][sprite.getWidth()];

        for (int y = 0; y < sprite.getHeight(); y++) {
            for (int x = 0; x < sprite.getWidth(); x++) {
                int argb = sprite.getRGB(x, y);

                int alpha = (argb >> 24) & 0xFF;
                int red = (argb >> 16) & 0xFF;
                int green = (argb >> 8) & 0xFF;
                int blue = argb & 0xFF;

                if (alpha == 0) {
                    buildable[y][x] = false;
                    continue;
                }

                boolean isBlack = (red == 0 && green == 0 && blue == 0);
                buildable[y][x] = !isBlack; // black = path/border => cannot place tower
            }
        }
    }

    public MapNumber getCurrentMap() {
        return currentMap;
    }

    public boolean isBuildable(Position p) {
        int x = p.getX(), y = p.getY();
        if (y < 0 || y >= buildable.length) return false;
        if (x < 0 || x >= buildable[0].length) return false;
        return buildable[y][x];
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
