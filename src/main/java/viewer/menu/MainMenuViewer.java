package viewer.menu;

import gui.GUI;
import model.Position;
import viewer.Color;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class MainMenuViewer {
    private final GUI gui;
    private Position origin;
    private BufferedImage sprite;

    public MainMenuViewer(GUI gui) {
        this.gui = gui;
        this.origin = new Position(10, 3);

        this.sprite = loadSprite("menu/banner.png");

        int screenWidth = gui.getWidth();
        //int screenHeight = gui.getHeight();

        int imageWidth = sprite.getWidth();
        //int imageHeight = sprite.getHeight();

        int originX = (screenWidth - imageWidth) / 2;
        //int originY = (screenHeight - imageHeight) / 2;

        this.origin = new Position(originX, 5);
    }

        /*
    public void draw() throws IOException {
        gui.clear();
        gui.drawText(new Position(40,20), "MAIN MENU", Color.WHITE);
        gui.refresh();
    }
    */
        private BufferedImage loadSprite(String resourcePath) {
            try (InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
                if (is == null) {
                    throw new IllegalStateException("Map image not found. Path " + resourcePath);
                }
                return ImageIO.read(is);
            } catch (IOException e){
                throw new IllegalStateException("Map image not found. Path " + resourcePath, e);
            }
        }

    public void draw() throws IOException {
        gui.clear();
        gui.drawText(new Position(40,20), "PLAY", Color.WHITE,Color.BLACK);
        gui.drawText(new Position(40,25), "OPTIONS", Color.WHITE,Color.BLACK);
        gui.drawText(new Position(40,30), "QUIT", Color.WHITE,Color.BLACK);

        if (sprite == null) return;

        for (int x = 0; x < sprite.getWidth(); x++) {
            for (int y = 0; y < sprite.getHeight(); y++) {

                int argb = sprite.getRGB(x, y);

                int alpha = (argb >> 24) & 0xFF;
                //if (alpha == 0) continue;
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
        gui.refresh();
        }
}

