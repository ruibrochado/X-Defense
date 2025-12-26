package com.aor.towerdefense.viewer.game;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.render.ImageRenderer;
import com.aor.towerdefense.viewer.render.ResourceImageLoader;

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
