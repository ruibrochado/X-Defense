package viewer.menu;

import gui.GUI;
import viewer.MenuImages;
import model.Position;
import viewer.Color;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class OptionsMenuViewer {
    private BufferedImage sprite;
    private MenuImages currentMenu;
    private final Position origin;

    public OptionsMenuViewer(MenuImages optionsMenu, Position origin) throws IOException {
        this.origin = origin;
        setMenu(optionsMenu);
    }

    private BufferedImage loadSprite(String resourcePath) throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath);
        if (is == null) {
            throw new IllegalStateException("Map image not found. Path " + resourcePath);
        }
        return ImageIO.read(is);
    }

    public void setMenu(MenuImages newMenu) throws IOException {
        this.currentMenu = newMenu;
        this.sprite = loadSprite(newMenu.getResourcePath());
    }

    public MenuImages getCurrentMap() {
        return currentMenu;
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

    public void drawVolumeBar(GUI gui, int volume){
        final int barSize = 20;
        int filled = (volume * barSize) / 100;

        String bar = "█".repeat(filled) + "-".repeat(barSize - filled);
        String text = "[" + bar + "] " + volume + "%";

        Position titlePos = new Position(43, 18);
        Position barPos = new Position(35, 20);

        gui.drawText(titlePos, "MUSIC", Color.WHITE, Color.BLACK);
        gui.drawText(barPos, text, Color.WHITE, Color.BLACK);
    }
}
