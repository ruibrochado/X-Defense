package viewer.game;

import gui.GUI;
import model.Position;
import viewer.render.ImageRenderer;
import viewer.render.ResourceImageLoader;

import java.awt.image.BufferedImage;
import java.io.IOException;

public class SpriteViewer {
    private final BufferedImage sprite;
    private final Position origin;

    public SpriteViewer(String resourcePath, Position origin) throws IOException {
        this.sprite = ResourceImageLoader.load(resourcePath);
        this.origin = origin;
    }

    public void draw(GUI gui) {
        ImageRenderer.draw(gui, sprite, origin);
    }
}
