package viewer.menu;

import gui.GUI;
import model.Position;
import viewer.render.ImageRenderer;
import viewer.render.ResourceImageLoader;

import java.awt.image.BufferedImage;
import java.io.IOException;

public class MainMenuViewer {
    private final GUI gui;
    private final Position origin;
    private final BufferedImage sprite;

    public MainMenuViewer(GUI gui) {
        this.gui = gui;

        try {
            this.sprite = ResourceImageLoader.load("menu/banner.png");
        } catch (IOException e) {
            throw new IllegalStateException("Menu image not found. Path menu/banner.png", e);
        }

        int screenWidth = gui.getWidth();
        int imageWidth = sprite.getWidth();
        int originX = (screenWidth - imageWidth) / 2;

        this.origin = new Position(originX, 5);
    }

    public void draw() throws IOException {
        ImageRenderer.draw(gui, sprite, origin);
    }
}
